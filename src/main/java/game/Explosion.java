package game;

/**
 * Represents a temporary explosion animation
 * displayed after collisions or destruction events.
 */
public class Explosion extends GameObject{
    private double duration;

    /**
     * Creates an explosion effect with a limited duration.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param explosion explosion image path
     * @param duration explosion duration in frames
     */
    public Explosion(double x, double y, String explosion, int duration) {
        super(x, y, explosion);
        this.duration = duration;
    }

    /**
     * Updates the explosion duration timer
     * and removes the explosion once finished.
     *
     * @param timescale current game timescale
     */
    public void update(double timescale) {
        if (!active) {
            return;
        }
        duration -= timescale;

        if (duration <= 0) {
            active = false;
        }
    }
}



