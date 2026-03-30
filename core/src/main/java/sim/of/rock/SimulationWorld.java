package sim.of.rock;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;

import java.util.ArrayList;
import java.util.List;

public class SimulationWorld {
    private final List<SimObject> objects;
    private final List<SimObject> backgroundObjects;
    private SimObject selected;
    boolean freeCam = false;
    boolean hideSelected = false;
    InputManager inputManager;


    public SimulationWorld(OrthographicCamera camera) {
        this.objects = new ArrayList<>();
        this.backgroundObjects = new ArrayList<>();
        addForeGroundObject(new Rocket(0,2,false,10));
        // this.objects.get(0).setAy(2);
        //this.objects.get(0).setVy(-5);
        for (int i = -10; i <= 10; i++) {
            addBackgroundObject(new SimObject(i*10,-0.5f,"grass_low.png",10.1f));
            addBackgroundObject(new SimObject(i*10,-3.5f,"dirt.png",10.1f));
        }
        //addBackgroundObject(new SimObject(0,-0.5f,"grass_low.png"));
        selected = objects.get(0);
        inputManager = new InputManager(camera);
    }
    public SimObject getSelected() {
        return selected;
    }
    public void step(float delta) {
        //reset state
        for (SimObject object : objects) {
            object.setAx(0);
            if (!Gdx.input.isKeyPressed(Input.Keys.L))
                object.setAy(0);
        }
        //possible changes from forces here:
        inputManager.pollInput(this, delta);

        //integration
        for (SimObject object : objects) {

            //apply gravitation
            if (!object.anchored) {
                if (!Gdx.input.isKeyPressed(Input.Keys.L))
                    object.addAccelerationForceY(-9.81f*object.getMass());
            }
            ///double eta=-1;
            //if(object.getAy()!=0)
            //    eta = (-object.getVy()+Math.sqrt(object.getVy()*object.getVy()-2*9.81f*object.getY()))/(-9.81);
            //System.out.println(eta);

            double ay = (object.getVy()*object.getVy())/(2*(object.getY()+0.001));
            //System.err.println(ay);
            if (Gdx.input.isKeyJustPressed(Input.Keys.L)) {
                object.setAy((float) ay);
            }


            //pos update 2nd derivative
            object.addVelocityX(object.getAx()*delta);
            object.addVelocityY(object.getAy()*delta);
            object.addX(object.getVx()*delta);
            object.addY(object.getVy()*delta);

            //collision with y=0
            if (object.getY()<0) {
                object.setY(0);
                object.setVy(-object.getVy()*0.5f);
                //if (Math.abs(object.getVy())<0.05) object.setVy(0);
                //if (Math.abs(object.getAy())<0.1) object.setAy(0);
            }
            object.calcPredictedPosition(1);
        }
    }
    public void addForeGroundObject(SimObject object) {
        objects.add(object);
    }
    public void addBackgroundObject(SimObject object) {
        backgroundObjects.add(object);
    }
    public void removeObject(SimObject object) {
        objects.remove(object);
    }
    public List<SimObject> getForegroundObjects() {
        return objects;
    }

    public void nextSelected() {
        int index = objects.indexOf(selected);
        index++;
        if (index >= objects.size()) index = 0;
        selected = objects.get(index);
    }

    public List<SimObject> getBackgroundObjects() {
        return backgroundObjects;
    }
}
