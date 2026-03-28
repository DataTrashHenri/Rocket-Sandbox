package sim.of.rock;

import com.badlogic.gdx.graphics.Texture;

import java.util.List;

public class Rocket extends SimObject{
    private Stage currentStage;
    private List<Stage> stages;
    private float fuel;
    private float maxFuel;
    private float thrust;
    private float maxThrust;

    public Rocket(float x, float y) {
        super(x, y);
        texture = new Texture("rocket_default.png");
    }
    public Rocket(float x, float y,float mass) {
        this(x,y);
        this.setMass(mass);
    }
    public Rocket(float x, float y,boolean anchored,float mass) {
        this(x,y);
        this.anchored=anchored;
        this.setMass(mass);
    }
}
