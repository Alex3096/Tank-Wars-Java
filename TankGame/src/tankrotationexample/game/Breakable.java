package tankrotationexample.game;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Breakable extends GameObject{
    private float x, y,angle;
    private BufferedImage img;
    private Rectangle hitBox;


    public Rectangle getHitBox() {
        return this.hitBox.getBounds();
    }
    public Breakable(int x, int y, BufferedImage img) {
        this.x = x;
        this.y = y;
        this.img = img;
        this.hitBox = new Rectangle((int)x,(int)y, img.getWidth(), img.getHeight());
    }


    @Override
    public void drawImage(Graphics2D g) {
        g.setColor(Color.BLUE);
        g.drawRect((int)x, (int)y, img.getWidth(), img.getHeight());
        g.drawImage(this.img,(int) x,(int) y,null);

    }
    @Override
    public void handleCollision(GameObject w, GameWorld gameWorld) {
        if (w instanceof Bullet) {
            System.out.println("Breakable wall hit by bullet!");
            gameWorld.markForRemoval(this); // Remove the breakable wall
            gameWorld.markForRemoval(w); // Remove the bullet
        }
    }

}
