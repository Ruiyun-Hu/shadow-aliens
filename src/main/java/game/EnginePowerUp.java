package game;

/**
 * Represents an engine powerup that temporarily
 * increases the player's movement speed.
 */
public class EnginePowerUp extends PowerUp{
    /**
     * Creates an engine powerup.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param enginePowerUp powerup image path
     * @param speed movement speed
     * @param arrivalTime frame when the powerup appears
     * @param duration effect duration in frames
     */
    public EnginePowerUp(double x, double y, String enginePowerUp, double speed, int arrivalTime, int duration) {
        super(x, y, enginePowerUp, speed, arrivalTime, duration);
    }

    /**
     * Applies the engine powerup effect to the player
     * and removes the powerup after collection.
     *
     * @param player player receiving the powerup effect
     */
    @Override
    public void apply(Player player) {
        player.activateEnginePowerUp(duration);
        deactivate();
    }
}
