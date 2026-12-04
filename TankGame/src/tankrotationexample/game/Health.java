package tankrotationexample.game;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class Health extends PowerUp {
    private float x, y, angle;
    private BufferedImage img;
    private Rectangle hitBox;

    public Rectangle getHitBox() {
        return this.hitBox.getBounds();
    }

    public Health(int x, int y, BufferedImage img) {
        this.x = x;
        this.y = y;
        this.img = img;
        this.hitBox = new Rectangle((int) x, (int) y, img.getWidth(), img.getHeight());
    }

    @Override
    public void drawImage(Graphics2D g) {
        AffineTransform rotation = AffineTransform.getTranslateInstance(x, y);
        rotation.rotate(Math.toRadians(angle), this.img.getWidth() / 2.0, this.img.getHeight() / 2.0);
        g.drawImage(img, rotation, null);
    }

    @Override
    public void handleCollision(GameObject w, GameWorld gameWorld) {
        if (w instanceof Tank) {
            applyEffect((Tank) w); // Apply the health effect on collision
            gameWorld.markForRemoval(this); // Remove the power-up after it's used
        }
    }

    @Override
    public void applyEffect(Tank tank) {
        tank.increaseHealth(20); // Custom logic to increase health
        System.out.println("Health power-up applied!");
    }
}
