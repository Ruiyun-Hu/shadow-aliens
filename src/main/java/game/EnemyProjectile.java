package game;

/**
 * Represents a projectile fired by enemies.
 */
public class EnemyProjectile extends Projectile{
    /**
     * Creates an enemy projectile.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param speed projectile movement speed
     * @param enemyProjectile projectile image path
     */
    public EnemyProjectile(double x, double y, double speed, String enemyProjectile) {
        super(x, y, speed, enemyProjectile);
    }
}
