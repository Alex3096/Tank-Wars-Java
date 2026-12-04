package tankrotationexample.game;

public abstract class PowerUp extends GameObject {
    public abstract void applyEffect(Tank tank);

    @Override
    public void handleCollision(GameObject w, GameWorld gameWorld) {
        if (w instanceof Tank) {
            applyEffect((Tank) w);
            gameWorld.markForRemoval(this); // Remove the power-up after use
        }
    }
}
