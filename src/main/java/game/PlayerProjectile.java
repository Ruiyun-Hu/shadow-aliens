package game;

/**
 * Represents a projectile fired by the player.
 */
public class PlayerProjectile extends Projectile{
    /**
     * Creates a player projectile.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param speed projectile movement speed
     * @param playerProjectile projectile image path
     */
    public PlayerProjectile(double x, double y, double speed, String playerProjectile) {
        super(x, y, speed, playerProjectile);
    }
    /**
     * Updates projectile movement and removes
     * the projectile once it leaves the screen.
     *
     * @param timeScale current game timescale
     */
    @Override
    public void update(double timeScale) {

        if (!active) {
            return;
        }

        y -= speed * timeScale;

        if (isOutOfScreen()) {
            deactivate();
        }
    }
}
