package sim.of.rock;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;

public class InputManager implements InputProcessor {
    OrthographicCamera camera;

    public InputManager(OrthographicCamera camera) {
        this.camera = camera;
        Gdx.input.setInputProcessor(this);
    }
    private boolean isKeyPressed(int keycode) {
        return Gdx.input.isKeyPressed(keycode);
    }
    private boolean isMouseButtonPressed(int button) {
        return Gdx.input.isButtonPressed(button);
    }
    private boolean isKeyJustPressed(int keycode) {
        return Gdx.input.isKeyJustPressed(keycode);
    }
    private boolean isMouseButtonJustPressed(int button) {
        return Gdx.input.isButtonJustPressed(button);
    }
    private float mouseX() {
        return camera.position.x + (Gdx.input.getX()-(Gdx.graphics.getWidth()/2f))* camera.zoom;
    }
    private float mouseY() {
        return camera.position.y - (Gdx.input.getY()-(Gdx.graphics.getHeight()/2f))*camera.zoom;
    }
    public void pollInput(SimulationWorld world,float delta) {
        //System.out.println(camera.zoom);
        if (isKeyJustPressed(Input.Keys.TAB)) {
            world.nextSelected();
        }
        if (isMouseButtonJustPressed(Input.Buttons.LEFT)) {
            world.addForeGroundObject(new SimObject(mouseX()/100,mouseY()/100,false));
            //System.out.println(camera.position);
        }
        if (isMouseButtonPressed(Input.Buttons.FORWARD)) {
            camera.zoom += delta;
            camera.update();
        }
        if (isMouseButtonPressed(Input.Buttons.BACK)) {
            camera.zoom -= delta;
            camera.update();
        }
        if (isKeyJustPressed(Input.Keys.F)) {
            world.freeCam = !world.freeCam;
        }
        if (isKeyJustPressed(Input.Keys.H)) {
            world.hideSelected = !world.hideSelected;
        }
        if (isKeyPressed(Input.Keys.SPACE)) {
            world.getSelected().addAccelerationForceY(150);
        }
        if (world.freeCam) {
            float dx = 0;
            float dy = 0;
            if (isKeyPressed(Input.Keys.W)) dy += delta;
            if (isKeyPressed(Input.Keys.S)) dy -= delta;
            if (isKeyPressed(Input.Keys.A)) dx -= delta;
            if (isKeyPressed(Input.Keys.D)) dx += delta;
            camera.position.x += dx*camera.zoom*600;
            camera.position.y += dy*camera.zoom*600;
            camera.update();
        } else {
            camera.position.lerp(new Vector3(world.getSelected().getX()*100,world.getSelected().getY()*100,0),10*delta);
            //camera.position.slerp()
        }

    }

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.ESCAPE) {
            Gdx.app.exit();
            return true;
        }
        return false;
    }

    @Override
    public boolean keyUp(int keycode) {
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        camera.zoom += amountY/10;
        if (camera.zoom < 0.1f) camera.zoom = 0.1f;
        camera.update();
        return true;
    }
}
