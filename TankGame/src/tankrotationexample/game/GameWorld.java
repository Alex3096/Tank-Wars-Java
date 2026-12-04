package tankrotationexample.game;
import tankrotationexample.GameConstants;
import tankrotationexample.Launcher;
import tankrotationexample.util.AssetManager;
import tankrotationexample.util.MapLoader;


import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.geom.AffineTransform;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

import java.util.Iterator;
import java.util.List;



/**
 * @author anthony-pc
 */
public class GameWorld extends JPanel implements Runnable {

    private BufferedImage world;
    private Tank t1;
    private Tank t2;
    private final Launcher lf;
    private long tick = 0;
    List<GameObject> gObjs = new ArrayList<>();
    private static List<GameObject> objectsToRemove = new ArrayList<>();

    public List<GameObject> getObjects() {
        return this.gObjs;
    }

    public void markForRemoval(GameObject obj) {
        if (obj instanceof Bullet) {
            gObjs.remove(obj);  // Remove Bullet from the game objects
        } else if (obj instanceof Breakable) {
            gObjs.remove(obj);  // Remove Breakable from the game objects
        } else if (obj instanceof Tank) {
            gObjs.remove(obj);  // remove Tank if needed (if the tank is destroyed)
        }
    }


    private void cleanUpObjects() {
        // Use an iterator to safely remove objects from gObjs while iterating over it
        Iterator<GameObject> iterator = gObjs.iterator();
        while (iterator.hasNext()) {
            GameObject obj = iterator.next();
            if (objectsToRemove.contains(obj)) {
                iterator.remove(); // Safely remove the object
            }
        }
        objectsToRemove.clear(); // Clear the list after removal
    }

    /**
     *
     */
    public GameWorld(Launcher lf) {
        this.lf = lf;
    }

    private void checkCollisions() {
        for (int i = 0; i < this.gObjs.size(); i++) {
            GameObject obj = this.gObjs.get(i);

            for (int j = 0; j < this.gObjs.size(); j++) {
                if (i == j) continue; // Skip self-collision

                GameObject obj2 = this.gObjs.get(j);
                if (obj.getHitBox().intersects(obj2.getHitBox())) {
                    obj.handleCollision(obj2, this); // Handle collision for obj
                    obj2.handleCollision(obj, this); // Handle collision in reverse order
                }
            }
        }
        cleanUpObjects(); // Clean up removed objects after collision check
    }


    @Override
    public void run() {
        try {
            Sound bg = AssetManager.getSound("bg")
                    .loopContinuously()
                    .setVolume(1.2f)
                    .play();
            while (true) {
                this.tick++;
                this.t1.update();
                this.t2.update();
                this.checkCollisions();

                // update tank
                //collision check
                //animation updates
                //manual GC
                this.repaint();   // redraw game
                /*
                 * Sleep for 1000/144 ms (~6.9ms). This is done to have our
                 * loop run at a fixed rate per/sec.
                */
                Thread.sleep(1000 / 144);
            }
        } catch (InterruptedException ignored) {
            System.out.println(ignored);
        }
    }

    /**
     * Reset game to its initial state.
     */
    public void resetGame() {
        this.tick = 0;
        this.t1.setX(300);
        this.t1.setY(300);
    }

    /**
     * Load all resources for Tank Wars Game. Set all Game Objects to their
     * initial state as well.
     */
    public void InitializeGame() {
        this.world = new BufferedImage(
                GameConstants.WORLD_WIDTH,
                GameConstants.WORLD_HEIGHT,
                BufferedImage.TYPE_INT_RGB
        );
       this.gObjs = MapLoader.loadMapObjects("level3",true);

        t1 = new Tank(300, 300, 0, 0, (short) 0, AssetManager.getSprite("tank1"));
        t2 = new Tank(GameConstants.WORLD_WIDTH - 400, 300, 0, 0, (short) 180, AssetManager.getSprite("tank2"));

        TankControl tc1 = new TankControl(t1, KeyEvent.VK_W, KeyEvent.VK_S, KeyEvent.VK_A, KeyEvent.VK_D, KeyEvent.VK_SPACE);
        TankControl tc2 = new TankControl(t2, KeyEvent.VK_UP, KeyEvent.VK_DOWN, KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT, KeyEvent.VK_ENTER);

        this.lf.getJf().addKeyListener(tc1);
        this.lf.getJf().addKeyListener(tc2);

        this.gObjs.add(t1);
        this.gObjs.add(t2);
    }
    private void drawFloor(Graphics buffer)
    {
    BufferedImage floor = AssetManager.getSprite("floor");
    for(int i =0; i<  GameConstants.WORLD_WIDTH; i+=320){
        for (int j =0; j< GameConstants.WORLD_HEIGHT; j+=240){
            buffer.drawImage(floor,i,j,null);
        }
    }
    }

    private void buildMinimap(Graphics2D window) {

        AffineTransform miniMapTransform = AffineTransform.getTranslateInstance(
                GameConstants.GAME_SCREEN_WIDTH/2f - (GameConstants.WORLD_WIDTH*.15)/2f,
                GameConstants.GAME_SCREEN_HEIGHT - GameConstants.WORLD_HEIGHT*.15 -35);
        miniMapTransform.scale(.15,.15);
        BufferedImage miniMap = this.world.getSubimage(0, 0,
                GameConstants.WORLD_WIDTH,
                GameConstants.WORLD_HEIGHT);
        window.drawImage(miniMap, miniMapTransform, null);

    }
    private void buildSplitScreen(Graphics window){
        BufferedImage lh = this.world.getSubimage(
                (int)this.t1.getScreenX(),
                (int)this.t1.getScreenY(),
                GameConstants.GAME_SCREEN_WIDTH/2,
                GameConstants.GAME_SCREEN_HEIGHT);
        window.drawImage(lh, 0 ,0, null);

        BufferedImage rh = this.world.getSubimage(
                (int)this.t2.getScreenX(),
                (int)this.t2.getScreenY(),
                GameConstants.GAME_SCREEN_WIDTH/2,
                GameConstants.GAME_SCREEN_HEIGHT);
        window.drawImage(rh, GameConstants.GAME_SCREEN_WIDTH/2,0, null);

    }

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        Graphics2D buffer = world.createGraphics();
        drawFloor(buffer);

        this.t1.drawImage(buffer);
        this.t2.drawImage(buffer);

        for (GameObject obj : gObjs) {
            obj.drawImage(buffer);
        }

        buildSplitScreen(g2);
        buildMinimap(g2);
    }
}
