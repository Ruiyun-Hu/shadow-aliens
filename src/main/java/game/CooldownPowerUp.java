package game;

/**
 * Represents the powerUp that can reduce cool down duration of player's shooting
 */
public class CooldownPowerUp extends PowerUp{
    /**
     * Creates a cooldown powerup that temporarily
     * reduces the player's shooting cooldown.
     *
     * @param x x-coordinate
     * @param y y-coordinate
     * @param cooldownPowerUp powerup image path
     * @param speed movement speed
     * @param arrivalTime frame when the powerup appears
     * @param duration effect duration in frames
     */
    public CooldownPowerUp(double x, double y, String cooldownPowerUp, double speed, int arrivalTime, int duration) {
        super(x, y, cooldownPowerUp, speed, arrivalTime, duration);
    }

    /**
     * Applies the cooldown powerup effect to the player
     * and removes the powerup after collection.
     *
     * @param player player receiving the powerup effect
     */
    @Override
    public void apply(Player player) {
        player.activateCooldownPowerUp(duration);
        deactivate();
    }
}
