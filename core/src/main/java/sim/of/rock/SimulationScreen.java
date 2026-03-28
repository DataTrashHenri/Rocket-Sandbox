package sim.of.rock;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;

public class SimulationScreen implements Screen {
    private OrthographicCamera camera;
    private SimulationRenderer renderer;
    private SimulationWorld world;


    public SimulationScreen() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth()/100f, Gdx.graphics.getHeight()/100f);
        renderer = new SimulationRenderer(camera);
        world = new SimulationWorld(camera);
    }
    @Override
    public void render(float delta) {


        if (!world.freeCam) {
            world.step(delta);
        }

        renderer.render(world);
        camera.update();

    }

    public void addObject(SimObject object) {
        world.addForeGroundObject(object);
    }

    @Override
    public void show() {

    }

    @Override
    public void resize(int width, int height) {
        camera.setToOrtho(false, width, height);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }
}
