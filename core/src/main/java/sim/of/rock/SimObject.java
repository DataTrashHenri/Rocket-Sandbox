package sim.of.rock;

import com.badlogic.gdx.graphics.Texture;

public class SimObject {
    protected Texture texture;
    float scale=1;

    boolean anchored = false;
    private float x =0;
    float predictedX;
    float predictedY;
    private float y=0;
    private float vx=0;
    private float vy=0;
    private float ax=0;
    private float ay=0;
    private float mass=1;
    private float angle=0;
    private float angularVelocity;
    private float angularAcceleration;


    public SimObject(float x, float y) {
        this.x = x;
        this.y = y;
        this.texture = new Texture("no-texture.png");
        this.anchored=false;
    }
    public SimObject(float x, float y,boolean anchored) {
        this.x = x;
        this.y = y;
        this.texture = new Texture("no-texture.png");
        this.anchored=anchored;
    }
    public SimObject(float x, float y,Texture texture, boolean anchored) {
        this.x = x;
        this.y = y;
        this.texture = texture;
        this.anchored=anchored;
    }
    public SimObject(float x, float y,String texture) {
        this(x,y,new Texture(texture),false);
    }
    public SimObject(float x, float y,String texture,float scale) {
        this(x,y,texture);
        this.scale = scale;
    }
    public SimObject(float x, float y,String texture,float scale,boolean anchored) {
        this(x,y,texture);
        this.scale = scale;
        this.anchored=anchored;
    }

    public void calcPredictedPosition(float delta) {
        predictedX = x + vx*delta;
        predictedY = y + vy*delta;
    }
    public void addAccelerationForceX(float force) {
        ax+=force/mass;
    }
    public void addAccelerationForceY(float force) {
        ay+=force/mass;
    }
    public void addVelocityX(float v) {
        vx+=v;
    }
    public void addVelocityY(float v) {
        vy+=v;
    }
    public void addX(float v) {
        x+=v;
    }
    public void addY(float v) {
        y+=v;
    }
    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }
    public float getVx() {
        return vx;
    }

    public void setVx(float vx) {
        this.vx = vx;
    }

    public float getVy() {
        return vy;
    }

    public void setVy(float vy) {
        this.vy = vy;
    }

    public float getAx() {
        return ax;
    }

    public void setAx(float ax) {
        this.ax = ax;
    }

    public float getAy() {
        return ay;
    }

    public void setAy(float ay) {
        this.ay = ay;
    }

    public float getMass() {
        return mass;
    }

    public void setMass(float mass) {
        this.mass = mass;
    }

    public float getAngle() {
        return angle;
    }

    public void setAngle(float angle) {
        this.angle = angle;
    }

    public float getAngularVelocity() {
        return angularVelocity;
    }

    public void setAngularVelocity(float angularVelocity) {
        this.angularVelocity = angularVelocity;
    }

    public float getAngularAcceleration() {
        return angularAcceleration;
    }

    public void setAngularAcceleration(float angularAcceleration) {
        this.angularAcceleration = angularAcceleration;
    }

}
