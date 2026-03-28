package sim.of.rock;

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
        addForeGroundObject(new Rocket(0,1,false,10));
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
        for (SimObject object : objects) {

            object.setAx(0);
            object.setAy(0);


            //apply gravitation
            if (!object.anchored) {
                object.setAy(-9.81f);
            }

            //request possible changes ( e.g Ax,Ay )
            inputManager.pollInput(this, delta);

            //pos update 2nd derivative
            object.setVx(object.getVx()+object.getAx()*delta);
            object.setVy(object.getVy()+object.getAy()*delta);
            object.setY(object.getY()+object.getVy()*delta);
            object.setX(object.getX()+object.getVx()*delta);

            //collision with y=0
            if (object.getY()<0) {
                object.setY(0);
                object.setVy(-object.getVy()*0.5f);

                //if (Math.abs(object.getVy())<0.05) object.setVy(0);
                //if (Math.abs(object.getAy())<0.1) object.setAy(0);
            }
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
