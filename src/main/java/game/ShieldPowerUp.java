package game;

/**
 * Represents a shield powerup that temporarily
 * grants player invincibility.
 */
public class ShieldPowerUp extends PowerUp {
    /**
     * Creates a shield powerup.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param shieldPowerUp powerup image path
     * @param speed movement speed
     * @param arrivalTime frame when the powerup appears
     * @param duration effect duration in frames
     */
    public ShieldPowerUp(double x, double y, String shieldPowerUp, double speed, int arrivalTime, int duration) {

        super(x, y, shieldPowerUp, speed, arrivalTime, duration);
    }

    /**
     * Applies the shield powerup effect
     * to the player and removes the powerup.
     *
     * @param player player receiving the powerup effect
     */
    @Override
    public void apply(Player player) {
        player.activateInvincibility(duration);
        deactivate();
    }
}