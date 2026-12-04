package tankrotationexample.game;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class Wall extends GameObject {
    private float x, y,angle;
    private BufferedImage img;
    private Rectangle hitBox;

    public Rectangle getHitBox() {
        return this.hitBox.getBounds();
    }
    public Wall(int x, int y, BufferedImage img) {
        this.x = x;
        this.y = y;
        this.img = img;
        this.hitBox = new Rectangle((int)x,(int)y, img.getWidth(), img.getHeight());
    }

    @Override
    public void drawImage(Graphics2D g) {
        g.setColor(Color.YELLOW);
        g.drawRect((int)x, (int)y, img.getWidth(), img.getHeight());
        g.drawImage(this.img,(int) x,(int) y,null);

    }

    @Override
    public void handleCollision(GameObject obj, GameWorld gameWorld) {
        if (obj instanceof Tank) {
            Tank tank = (Tank) obj;
            Rectangle tankHitBox = tank.getHitBox();

            if (this.hitBox.intersects(tankHitBox)) {
                System.out.println("Tank hit a wall!");

                // Instead of stopping the tank, you could push it back a little bit.
                // Here's an example of bouncing back:
                float pushBackDistance = 1; // adjust as needed
                tank.setX(tank.getX() - pushBackDistance);  // Update X position
                tank.setY(tank.getY() - pushBackDistance);  // Update Y position
            }
        } else if (obj instanceof Bullet) {
            Bullet bullet = (Bullet) obj;
            Rectangle bulletHitBox = bullet.getHitBox();

            if (this.hitBox.intersects(bulletHitBox)) {
                System.out.println("Bullet hit the wall!");
                gameWorld.markForRemoval(bullet); // remove the bullet on collision
            }
        }
    }
}
