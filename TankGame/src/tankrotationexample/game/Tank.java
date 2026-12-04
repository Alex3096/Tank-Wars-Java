package tankrotationexample.game;

import tankrotationexample.GameConstants;
import tankrotationexample.util.AssetManager;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/**
 * Tank class for managing the tank's movements, collisions, health, and power-ups.
 */
public class Tank extends GameObject {

    private float x;
    private float y;
    private float screenX, screenY;
    private float vx;
    private float vy;
    private float angle;

    private float R = 5;
    private float ROTATIONSPEED = 3.0f;

    private BufferedImage img;
    private boolean UpPressed;
    private boolean DownPressed;
    private boolean RightPressed;
    private boolean LeftPressed;
    private boolean shootPressed;
    private long delay = 2000;
    private long timeSinceLastShot = 0;
    private int health = 100;
    private boolean isAlive = true;
    private float speed = 5.0f;
    private boolean shieldActive = false;
    private GameWorld gameWorld;

    List<Bullet> ammo = new ArrayList<>();

    private Rectangle hitBox;

    // Increase speed of tank
    public void increaseSpeed(float amount) {
        this.speed += amount;
        System.out.println("Tank speed increased to " + this.speed);
    }

    // Activate shield
    public void activateShield() {
        this.shieldActive = true;
        System.out.println("Shield activated!");
    }

    // Deactivate shield
    public void deactivateShield() {
        this.shieldActive = false;
        System.out.println("Shield deactivated!");
    }

    // Increase health of the tank
    public void increaseHealth(int amount) {
        this.health += amount;
        if (this.health > 100) {
            this.health = 100;  // Prevent health from exceeding a maximum value, e.g., 100
        }
        System.out.println("Tank health: " + this.health);
    }

    // Take damage with shield protection
    public void takeDamage(int damage) {
        if (!isAlive) return; // Ignore if already destroyed
        if (shieldActive) {
            damage = damage / 2;  // Example: Shield reduces damage by half
            System.out.println("Damage reduced by shield!");
        }
        health -= damage;
        System.out.println("Tank took " + damage + " damage! Remaining health: " + health);
        if (health <= 0) {
            isAlive = false;
            System.out.println("Tank is destroyed!");
            gameWorld.markForRemoval(this); // Mark the tank for removal from the game
        }
    }

    // Get hitbox for collision detection
    public Rectangle getHitBox() {
        return this.hitBox.getBounds();
    }

    // Get screen position of the tank
    public float getScreenX() {
        return screenX;
    }

    // Get screen position of the tank
    public float getScreenY() {
        return screenY;
    }

    // Stop tank movement
    public void stop() {
        // Assuming `vx` and `vy` are the velocity components of the tank
        this.vx = 0;
        this.vy = 0;
    }

    @Override
    public void handleCollision(GameObject w, GameWorld gameWorld) {
        if (w instanceof Wall || w instanceof Breakable) {
            System.out.println("Tank hit a wall!");
            this.vx = 0; // Stop horizontal movement
            this.vy = 0; // Stop vertical movement
            return; // Avoid further collision handling
        } else if (w instanceof Bullet) {
            System.out.println("Tank hit by bullet!");
            this.takeDamage(((Bullet) w).getDamage()); // Apply damage
            gameWorld.markForRemoval(w); // Remove the bullet
        } else if (w instanceof PowerUp) {
            System.out.println("Tank collected a power-up!");
            ((PowerUp) w).applyEffect(this);
            gameWorld.markForRemoval(w); // Remove the power-up
        }
    }

    // Constructor for tank
    Tank(float x, float y, float vx, float vy, float angle, BufferedImage img) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
        this.img = img;
        this.angle = angle;
        this.hitBox = new Rectangle((int) x, (int) y, img.getWidth(), img.getHeight());
        this.health = 100; // Initialize health
        this.isAlive = true; // Initialize as alive
    }

    // Constructor for tank with initial position
    Tank(float x, float y, BufferedImage img) {
        this.x = x;
        this.y = y;
        this.img = img;
        this.vx = 0;
        this.vy = 0;
        this.angle = 0;
        // Initialize health and alive status
    }

    // Setters for position
    void setX(float x) {
        this.x = x;
    }

    void setY(float y) {
        this.y = y;
    }

    // Toggle movement and shooting states
    void toggleUpPressed() {
        this.UpPressed = true;
    }

    void toggleDownPressed() {
        this.DownPressed = true;
    }

    void toggleRightPressed() {
        this.RightPressed = true;
    }

    void toggleLeftPressed() {
        this.LeftPressed = true;
    }

    void toggleShootPressed() {
        this.shootPressed = true;
    }

    void unToggleUpPressed() {
        this.UpPressed = false;
    }

    void unToggleDownPressed() {
        this.DownPressed = false;
    }

    void unToggleRightPressed() {
        this.RightPressed = false;
    }

    void unToggleLeftPressed() {
        this.LeftPressed = false;
    }

    void unToggleShootPressed() {
        this.shootPressed = false;
    }

    // Update tank movement and actions
    void update() {
        if (this.UpPressed) {
            this.moveForwards();
        }

        if (this.DownPressed) {
            this.moveBackwards();
        }

        if (this.LeftPressed) {
            this.rotateLeft();
        }

        if (this.RightPressed) {
            this.rotateRight();
        }

        long currentTime = System.currentTimeMillis();
        if (this.shootPressed && currentTime > this.timeSinceLastShot + this.delay) {
            AssetManager.getSound("bulletshoot").play();
            Bullet b = new Bullet(x, y, angle, AssetManager.getSprite("bullet"));
            this.ammo.add(b);
            this.timeSinceLastShot = System.currentTimeMillis();
        }

        // Update bullets
        for (int i = 0; i < this.ammo.size(); i++) {
            this.ammo.get(i).update();
        }

        centerScreen();
        this.hitBox.setLocation((int) x, (int) y);
    }

    // Center the screen based on the tank's position
    private void centerScreen() {
        this.screenX = this.x - GameConstants.GAME_SCREEN_WIDTH / 4f;
        this.screenY = this.y - GameConstants.GAME_SCREEN_HEIGHT / 4f;

        if (screenX < 0) screenX = 0;
        if (screenY < 0) screenY = 0;

        if (screenX > GameConstants.WORLD_WIDTH - GameConstants.GAME_SCREEN_WIDTH / 2f) {
            this.screenX = GameConstants.WORLD_WIDTH - GameConstants.GAME_SCREEN_WIDTH / 2f;
        }

        if (this.screenY > GameConstants.WORLD_HEIGHT - GameConstants.GAME_SCREEN_HEIGHT) {
            this.screenY = GameConstants.WORLD_HEIGHT - GameConstants.GAME_SCREEN_HEIGHT;
        }
    }

    // Prevent the tank from moving off-screen
    private void checkBorder() {
        if (x < 30) {
            x = 30;
        }
        if (x >= GameConstants.WORLD_WIDTH - 88) {
            x = GameConstants.WORLD_WIDTH - 88;
        }
        if (y < 40) {
            y = 40;
        }
        if (y >= GameConstants.WORLD_HEIGHT - 80) {
            y = GameConstants.WORLD_HEIGHT - 80;
        }
    }

    // Rotate the tank left
    private void rotateLeft() {
        this.angle -= this.ROTATIONSPEED;
    }

    // Rotate the tank right
    private void rotateRight() {
        this.angle += this.ROTATIONSPEED;
    }

    // Move the tank backwards
    private void moveBackwards() {
        vx = Math.round(R * Math.cos(Math.toRadians(angle)));
        vy = Math.round(R * Math.sin(Math.toRadians(angle)));
        x -= vx;
        y -= vy;
        checkBorder();
    }

    // Move the tank forwards
    private void moveForwards() {
        vx = Math.round(R * Math.cos(Math.toRadians(angle)));
        vy = Math.round(R * Math.sin(Math.toRadians(angle)));
        x += vx;
        y += vy;
        checkBorder();
    }

    // Display tank properties as string
    @Override
    public String toString() {
        return "x=" + x + ", y=" + y + ", angle=" + angle;
    }

    // Draw the tank's image on screen
    public void drawImage(Graphics2D g) {
        if (!isAlive) return; // Do not draw if the tank is destroyed

        AffineTransform rotation = AffineTransform.getTranslateInstance(x, y);
        rotation.rotate(Math.toRadians(angle), this.img.getWidth() / 2.0, this.img.getHeight() / 2.0);
        g.drawImage(this.img, rotation, null);

        g.setColor(Color.RED);
        g.drawRect((int) x, (int) y, this.img.getWidth(), this.img.getHeight());

        // Draw health bar
        g.setColor(Color.GREEN);
        int healthBarWidth = this.img.getWidth() * health / 100;
        g.fillRect((int) x, (int) y - 10, healthBarWidth, 5);

        // Draw bullets
        for (Bullet bullet : this.ammo) {
            bullet.drawImage(g);
        }
    }

    // Get the tank's X position
    public float getX() {
        return x;
    }

    // Get the tank's Y position
    public float getY() {
        return y;
    }
}

