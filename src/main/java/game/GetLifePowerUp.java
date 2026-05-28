package game;

/**
 * Represents a powerup that grants
 * the player an additional life.
 */
public class GetLifePowerUp extends PowerUp{
    /**
     * Creates a life powerup.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param getLifePowerUp powerup image path
     * @param speed movement speed
     * @param arrivalTime frame when the powerup appears
     */
    public GetLifePowerUp(double x, double y, String getLifePowerUp, double speed, int arrivalTime) {
        super(x, y, getLifePowerUp, speed, arrivalTime, 0);
    }

    /**
     * Grants the player an extra life
     * and removes the powerup after collection.
     *
     * @param player player receiving the powerup effect
     */
    @Override
    public void apply(Player player) {
        player.addLife();
        deactivate();
    }
}
