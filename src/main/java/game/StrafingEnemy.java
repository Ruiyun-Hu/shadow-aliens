package game;
/**
 * Represents an enemy that moves diagonally
 * and bounces horizontally across the screen.
 */
public class StrafingEnemy extends Enemy {

    private int direction;
    /**
     * Creates a strafing enemy with horizontal
     * bouncing movement behaviour.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param speed enemy movement speed
     * @param image enemy image path
     * @param arrivalTime frame when the enemy appears
     * @param scoreValue score gained when destroyed
     */
    public StrafingEnemy(double x,
                         double y,
                         double speed,
                         String image,
                         int arrivalTime,
                         int scoreValue) {

        super(x, y, speed, image, arrivalTime, scoreValue);

        if (x < ShadowAliens.screenWidth / 2.0) {
            direction = -1;
        } else {
            direction = 1;
        }
    }
    /**
     * Updates enemy movement, horizontal bouncing,
     * and screen boundary handling.
     *
     * @param timeScale current game timescale
     */
    @Override
    public void update(double timeScale) {
        if (!active) {
            return;
        }

        y += speed * timeScale;
        x += speed * direction * timeScale;

        if (x < getWidth() / 2.0) {
            x = getWidth() / 2.0;
            direction = 1;
        }

        if (x > ShadowAliens.screenWidth - getWidth() / 2.0) {
            x = ShadowAliens.screenWidth - getWidth() / 2.0;
            direction = -1;
        }

        if (y > ShadowAliens.screenHeight + getHeight() / 2.0) {
            deactivate();
        }
    }
}