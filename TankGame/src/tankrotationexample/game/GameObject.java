package tankrotationexample.game;

import tankrotationexample.util.AssetManager;

import java.awt.*;

public abstract class GameObject {


    public static GameObject newInstance(String type, int x, int y) {
        return switch(type){
            case "9","3" -> new Wall(x,y, AssetManager.getSprite("unbreak"));
            case "2" -> new Breakable(x,y, AssetManager.getSprite("break"));
            case "4"-> new Shield(x,y, AssetManager.getSprite("shield"));
            case "5" -> new Speed(x,y, AssetManager.getSprite("speed"));
            case "6"-> new Health(x,y, AssetManager.getSprite("health"));
            case "tank1" -> new Tank(x,y, AssetManager.getSprite("tank1"));
            case "tank2" -> new Tank(x,y, AssetManager.getSprite("tank2"));
            default -> throw new IllegalArgumentException("Unknown object type :: %s".formatted(type));
        };
    }


    public abstract void drawImage(Graphics2D g);

    public abstract Rectangle getHitBox();

    public abstract void handleCollision(GameObject w, GameWorld gameWorld);
}
