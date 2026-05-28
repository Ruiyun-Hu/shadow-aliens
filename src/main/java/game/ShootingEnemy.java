package game;

/**
 * Represents an enemy capable of
 * periodically firing projectiles.
 */
public class ShootingEnemy extends Enemy {

    private final int firingRate;
    private final String enemyProjectile;
    private final double projectileSpeed;

    private int lastShotFrame;
    /**
     * Creates a shooting enemy with projectile
     * firing behaviour.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param speed enemy movement speed
     * @param image enemy image path
     * @param arrivalTime frame when the enemy appears
     * @param scoreValue score gained when destroyed
     * @param firingRate shooting interval in frames
     * @param enemyProjectile projectile image path
     * @param projectileSpeed projectile movement speed
     */
    public ShootingEnemy(double x, double y, double speed, String image,
                         int arrivalTime, int scoreValue, int firingRate, String enemyProjectile,
                         double projectileSpeed) {
        super(x, y, speed, image, arrivalTime, scoreValue);
        this.firingRate = firingRate;
        this.enemyProjectile = enemyProjectile;
        this.projectileSpeed = projectileSpeed;
        this.lastShotFrame = arrivalTime;
    }

    /**
     * Checks whether the enemy should fire
     * a projectile during the current frame.
     *
     * @param frameCount current frame count
     * @return true if the enemy should shoot
     */
    public boolean shouldShoot(int frameCount) {
        return isActive() && frameCount >= lastShotFrame + ((double)firingRate / ShadowAliens.timeScale);
    }

    /**
     * Creates a projectile fired by the enemy.
     *
     * @param frameCount current frame count
     * @return newly created enemy projectile
     */
    public EnemyProjectile shoot(int frameCount) {
        lastShotFrame = frameCount;

        return new EnemyProjectile(x, y + getHeight() / 2.0, projectileSpeed, enemyProjectile);
    }
}
