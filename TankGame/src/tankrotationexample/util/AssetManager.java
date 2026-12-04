package tankrotationexample.util;
import tankrotationexample.game.Sound;

import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import java.awt.image.BufferedImage;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class AssetManager {
    private static final Map<String, BufferedImage> sprites = new HashMap<>();
    private static final Map<String, Sound> sounds = new HashMap<>();
    private static final Map<String, List<BufferedImage>> animations = new HashMap<>();

    private static BufferedImage loadSprite(String fileName){
        try{
            return  ImageIO.read(
                    Objects.requireNonNull(
                            AssetManager.class.getClassLoader().getResource(fileName),
                            "Could not find %s".formatted(fileName))
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static BufferedImage getSprite(String type) {
        if(!sprites.containsKey(type)){
            throw new IllegalArgumentException("%s was not found in sprite map".formatted(type));
        }
        return AssetManager.sprites.get(type);
    }
    private static void loadSprites(){

        AssetManager.sprites.put("tank1", loadSprite("tank/tank1.png"));
        AssetManager.sprites.put("tank2", loadSprite("tank/tank2.png"));
        AssetManager.sprites.put("bullet", loadSprite("bullet/bullet.jpg"));
        AssetManager.sprites.put("rocket1", loadSprite("bullet/rocket1.png"));
        AssetManager.sprites.put("rocket2", loadSprite("bullet/rocket2.png"));
        AssetManager.sprites.put("floor", loadSprite("floor/bg.bmp"));
        AssetManager.sprites.put("health", loadSprite("powerups/health.png"));
        AssetManager.sprites.put("speed", loadSprite("powerups/speed.png"));
        AssetManager.sprites.put("shield", loadSprite("powerups/shield.png"));
        AssetManager.sprites.put("unbreak", loadSprite("wall/wall1.png"));
        AssetManager.sprites.put("break", loadSprite("wall/wall2.png"));
        AssetManager.sprites.put("menu", loadSprite("menu/title.png"));

    }

    private static Sound loadSound(String path)throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        AudioInputStream ais = AudioSystem.getAudioInputStream(
                Objects.requireNonNull(
                        AssetManager.class.getClassLoader().getResourceAsStream(path)
                )
        );
        Clip c = AudioSystem.getClip();
        c.open(ais);
        return new Sound(c);

    }
    private static void loadSounds(){
        try{
            AssetManager.sounds.put("bullethit", loadSound("sounds/bullet.wav"));
        AssetManager.sounds.put("bulletshoot", loadSound("sounds/bullet_shoot.wav"));
        AssetManager.sounds.put("explosion", loadSound("sounds/explosion.wav"));
        AssetManager.sounds.put("pickup", loadSound("sounds/pickup.wav"));
        AssetManager.sounds.put("shooting", loadSound("sounds/shotfiring.wav"));
        AssetManager.sounds.put("bg", loadSound("sounds/Music.mid"));
    }catch (UnsupportedAudioFileException | LineUnavailableException | IOException e){
        System.err.println("Could not load sounds!");
        throw new RuntimeException(e);}
    }
    public static Sound getSound(String key){
        if(!AssetManager.sounds.containsKey(key)){
            throw new IllegalArgumentException("%s was not found in sound map".formatted(key));
        }
        return AssetManager.sounds.get(key);
    }
    private static void loadAnimations(){

    }
    public static void loadAssets(){
        loadSprites();
        loadSounds();
        loadAnimations();
    }

}
