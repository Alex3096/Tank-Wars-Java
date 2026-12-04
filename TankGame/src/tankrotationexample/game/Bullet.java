package tankrotationexample.game;

import tankrotationexample.GameConstants;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class Bullet extends GameObject {
    private float x,y,angle,vx ,vy;
    private float R=10;
    private BufferedImage img;
    private boolean collided = false;
    private Rectangle hitBox;
    private int damage = 10;
    private GameWorld gameWorld;


    public Rectangle getHitBox() {
        return this.hitBox.getBounds();
    }

    public Bullet(float x, float y, float angle, BufferedImage img) {
        this.x = x;
        this.y = y;
        this.angle = angle;
        this.img = img;
        this.hitBox = new Rectangle((int)x, (int)y, img.getWidth(), img.getHeight());
    }


    public Bullet(float x, float y, float angle,GameWorld gameWorld, BufferedImage img) {
        this.x = x;
        this.y = y;
        this.img = img;
        this.angle = angle;
        this.hitBox = new Rectangle((int)x,(int)y, img.getWidth(), img.getHeight());
        this.gameWorld = gameWorld;
    }
    public Bullet(float x, float y, float angle, int damage, BufferedImage img) {
        this.x = x;
        this.y = y;
        this.img = img;
        this.angle = angle;
        this.damage = damage;
        this.hitBox = new Rectangle((int) x, (int) y, img.getWidth(), img.getHeight());
    }


    public void update() {
        vx = Math.round(R * Math.cos(Math.toRadians(angle)));
        vy = Math.round(R * Math.sin(Math.toRadians(angle)));
        x += vx;
        y += vy;
        checkBorder();
        this.hitBox.setLocation((int) x, (int) y);

        // Check for collisions with other objects
        if (gameWorld != null) {
            for (GameObject obj : gameWorld.getObjects()) {
                if (this.hitBox.intersects(obj.getHitBox())) {
                    handleCollision(obj, gameWorld); // Handle the collision
                }
            }
        }
    }


    private void checkBorder() {
        if (x < 30) {
            collided = true;
            x = 30;
        }
        if (x >= GameConstants.WORLD_WIDTH - 50) {
            collided = true;
            x = GameConstants.WORLD_WIDTH - 50;
        }
        if (y < 40) {
            collided = true;
            y = 40;
        }
        if (y >= GameConstants.WORLD_HEIGHT - 50) {
            collided = true;
            y = GameConstants.WORLD_HEIGHT - 50;
        }
    }
    @Override
    public void drawImage(Graphics2D g) {
        if(!collided){
        AffineTransform rotation = AffineTransform.getTranslateInstance(x, y);
        rotation.rotate(Math.toRadians(angle), this.img.getWidth() / 2.0, this.img.getHeight() / 2.0);
        rotation.scale(3,3);
        g.drawImage(img, rotation, null);
        g.setColor(Color.cyan);
        g.fillRect((int)x, (int)y, img.getWidth(), img.getHeight());

        }

    }

    @Override
    public void handleCollision(GameObject w, GameWorld gameWorld) {
        if (w instanceof Tank) {
            System.out.println("Bullet hit a tank!");
            gameWorld.markForRemoval(this); // Remove the bullet
        } else if (w instanceof Wall) {
            System.out.println("Bullet hit a wall!");
            gameWorld.markForRemoval(this); // Remove the bullet
            // Only remove breakable walls
            if (w instanceof Breakable) {
                System.out.println("Bullet hit a breakable wall!");
                gameWorld.markForRemoval(w); // Destroy the breakable wall
            }
        }
    }

    public int getDamage() {
        return this.damage;
    }
}
