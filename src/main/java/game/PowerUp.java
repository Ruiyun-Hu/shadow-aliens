package game;

/**
 * Represents a collectible powerup object.
 * Powerups provide temporary or instant effects
 * when collected by the player.
 */
public abstract class PowerUp extends GameObject {

    protected double speed;
    protected int duration;
    protected int arrivalTime;
    protected boolean hit;

    /**
     * Creates a powerup with movement,
     * spawning, and effect properties.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param powerUp powerup image path
     * @param speed movement speed
     * @param arrivalTime frame when the powerup appears
     * @param duration effect duration in frames
     */
    public PowerUp(double x, double y, String powerUp, double speed, int arrivalTime, int duration) {
        super(x, y, powerUp);
        this.speed = speed;
        this.duration = duration;
        this.arrivalTime = arrivalTime;
        this.active = false;
        this.hit = false;
    }

    /**
     * Activates the powerup once the current frame
     * reaches the arrival time.
     *
     * @param frameCount current frame count
     */
    public void tryActivate(int frameCount) {
        if (frameCount >= arrivalTime) {
            activate();
        }
    }

    /**
     * Updates powerup movement and removes
     * the powerup once it leaves the screen.
     *
     * @param timeScale current game timescale
     */
    @Override
    public void update(double timeScale) {
        if (!active) {
            return;
        }
        y += speed * timeScale;
        if (y > ShadowAliens.screenHeight + getHeight()) {
            deactivate();
        }
    }

    /**
     * Deactivates the powerup after collection
     * or when leaving the screen.
     */
    @Override
    public void deactivate() {
        active = false;
        hit = true;
    }

    /**
     * Checks whether the powerup has been collected.
     *
     * @return true if the powerup has been collected
     */
    public boolean isHit() {
        return hit;
    }

    /**
     * Applies the powerup effect to the player.
     *
     * @param player player receiving the powerup effect
     */
    public abstract void apply(Player player);

    public int getArrivalTime() {
        return arrivalTime;
    }
}