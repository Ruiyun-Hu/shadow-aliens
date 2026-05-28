package game;
/**
 * Represents a generic projectile in the game.
 * Handles projectile movement and screen removal.
 */
public abstract class Projectile extends GameObject {
    protected double speed;

    /**
     * Creates a projectile with movement speed
     * and display image properties.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param speed projectile movement speed
     * @param Projectile projectile image path
     */
    public Projectile(double x, double y, double speed, String Projectile) {
        super(x, y, Projectile);
        this.speed = speed;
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

        y += speed * timeScale;

        if (isOutOfScreen()) {
            deactivate();
        }
    }

    /**
     * Checks whether the projectile has moved
     * outside the screen boundaries.
     *
     * @return true if the projectile is outside the screen
     */
    public boolean isOutOfScreen() {
        return y < -getHeight() / 2.0 || y > ShadowAliens.screenHeight + getHeight() / 2.0;
    }
}
