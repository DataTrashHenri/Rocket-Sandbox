package sim.of.rock;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class SimulationRenderer {
    private OrthographicCamera camera;

    private SpriteBatch batch;
    private SpriteBatch uiBatch;

    private ShapeRenderer shapeRenderer;
    private ShapeRenderer uiRenderer;

    private FontTyper fontTyper;

    public SimulationRenderer(OrthographicCamera camera) {
        this.camera = camera;
        this.batch = new SpriteBatch();
        this.uiBatch = new SpriteBatch();
        this.shapeRenderer = new ShapeRenderer();
        this.uiRenderer = new ShapeRenderer();
        this.fontTyper = new FontTyper();
        batch.setProjectionMatrix(camera.combined);
        shapeRenderer.setProjectionMatrix(camera.combined);
    }
    public void render(SimulationWorld world) {
        Gdx.gl.glClearColor(0.15f, 0.15f, 0.2f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.setProjectionMatrix(camera.combined);
        shapeRenderer.setProjectionMatrix(camera.combined);

        batch.begin();
        for (SimObject backgroundObject : world.getBackgroundObjects()) {
            draw(backgroundObject,backgroundObject.scale);
        }
        for (SimObject object : world.getForegroundObjects()) {
            draw(object,object.scale);
        }
        batch.end();
        uiBatch.begin();
        fontTyper.drawAll(uiBatch);
        fontTyper.drawDebug(world.getSelected(),uiBatch);

        uiBatch.end();

        //Highlights selected, NO BATCH USE AFTER HERE
        if (!world.hideSelected) {
            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            shapeRenderer.setColor(1,0.5f,0,1);
            outline(world.getSelected());
            shapeRenderer.end();
        }
        if (world.freeCam) {
            uiRenderer.begin(ShapeRenderer.ShapeType.Line);
            uiRenderer.setColor(0,1,0,0.5f);
            uiRenderer.rect(1,1,Gdx.graphics.getWidth()-1,Gdx.graphics.getHeight()-2);
            uiRenderer.end();
        }

    }
    private void outline(SimObject object) {
        int width = (int) (object.texture.getWidth()*getScaleInverted(object)*object.scale);
        int height = (int) (object.texture.getHeight()*getScaleInverted(object)*object.scale);
        shapeRenderer.rect(object.getX()*100-width/2f,object.getY()*100-width/2f,width,height);
    }
    private void draw(SimObject object,float scale) {
        int width = (int) (object.texture.getWidth()*getScaleInverted(object)*scale);
        int height = (int) (object.texture.getHeight()*getScaleInverted(object)*scale);
        batch.draw(object.texture, object.getX()*100 -width/2f, object.getY()*100-height/2f,width,height);
    }
    private void draw(SimObject object) {
        draw(object,1);
    }
    private float getScaleInverted(SimObject object) {
        return 1f/(Math.max(object.texture.getWidth(),object.texture.getHeight())/100f);
    }
}
