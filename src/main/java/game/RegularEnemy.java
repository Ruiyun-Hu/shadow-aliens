package game;

/**
 * Represents a standard enemy with
 * basic downward movement behaviour.
 */
public class RegularEnemy extends Enemy {
    /**
     * Creates a regular enemy.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param speed enemy movement speed
     * @param image enemy image path
     * @param arrivalTime frame when the enemy appears
     * @param scoreValue score gained when destroyed
     */
    public RegularEnemy(double x, double y, double speed, String image, int arrivalTime, int scoreValue) {
        super(x, y, speed, image, arrivalTime, scoreValue);
    }
}
