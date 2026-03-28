package sim.of.rock;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.ArrayList;
import java.util.List;

public class FontTyper {
    private BitmapFont font;
    private List<String> lines;
    public FontTyper() {
        font = new BitmapFont();
        lines = new ArrayList<>();
        lines.add(control("F","Enable Freecam"));
        lines.add(control("H","Hide Selected"));
        lines.add(control("TAB","Next Selected"));
        lines.add(control("SPACE","Add Object"));
        lines.add(control("W","Move Up"));
        lines.add(control("S","Move Down"));
        lines.add(control("A","Move Left"));
        lines.add(control("D","Move Right"));
        lines.add(control("ESC","Exit"));
        lines.add(control("SCROLL-UP","Zoom In"));
        lines.add(control("SCROLL-DOWN","Zoom Out"));
    }
    public void draw(SpriteBatch batch, String text, float x, float y) {
        font.draw(batch,text,x,y);
    }
    public void drawAll(SpriteBatch batch) {
        int y = Gdx.graphics.getHeight()-20;
        draw(batch,"FPS: "+Gdx.graphics.getFramesPerSecond(),Gdx.graphics.getWidth()-300,y);
        y-=20;
        for (String line : lines) {
            draw(batch,line,Gdx.graphics.getWidth()-300,y);
            y-=20;
        }
    }
    private String control(String text,String control) {
        return text+ " -> "+control+" <-";
    }
    public void drawDebug(SimObject object,SpriteBatch batch) {
        font.draw(batch,"x = "+object.getX()+",y = "+object.getY(),10,Gdx.graphics.getHeight()-20);
        font.draw(batch,"vx = "+object.getVx()+",vy = "+object.getVy(),10,Gdx.graphics.getHeight()-40);
        font.draw(batch,"ax = "+object.getAx()+",ay = "+object.getAy(),10,Gdx.graphics.getHeight()-60);
        font.draw(batch,"mass = "+object.getMass(),10,Gdx.graphics.getHeight()-80);

    }

}
