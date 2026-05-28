package game;

import java.util.ArrayList;

/**
 * Manages all projectiles and explosions
 * currently active in the game.
 */
public class ProjectileManager {

    private final ArrayList<PlayerProjectile> playerProjectiles;
    private final ArrayList<EnemyProjectile> enemyProjectiles;
    private final ArrayList<Explosion> explosions;

    /**
     * Creates a projectile manager and initialises
     * projectile and explosion collections.
     */
    public ProjectileManager() {
        playerProjectiles = new ArrayList<>();
        enemyProjectiles = new ArrayList<>();
        explosions = new ArrayList<>();
    }

    /**
     * Updates all active projectiles and explosions.
     *
     * @param timeScale current game timescale
     */
    public void update(double timeScale) {
        for (PlayerProjectile projectile : playerProjectiles) {
            projectile.update(timeScale);
        }

        for (EnemyProjectile projectile : enemyProjectiles) {
            projectile.update(timeScale);
        }

        for (Explosion explosion : explosions) {
            explosion.update(timeScale);
        }
    }

    /**
     * Draws all active projectiles and explosions.
     */
    public void draw() {
        for (PlayerProjectile projectile : playerProjectiles) {
            projectile.draw();
        }

        for (EnemyProjectile projectile : enemyProjectiles) {
            projectile.draw();
        }

        for (Explosion explosion : explosions) {
            explosion.draw();
        }
    }

    /**
     * Removes inactive or off-screen projectiles
     * and completed explosions.
     */
    public void removeInactiveObjects() {
        playerProjectiles.removeIf(projectile ->
                !projectile.isActive() || projectile.isOutOfScreen()
        );

        enemyProjectiles.removeIf(projectile ->
                !projectile.isActive() || projectile.isOutOfScreen()
        );

        explosions.removeIf(explosion -> !explosion.isActive());
    }

    /**
     * Adds a player projectile to the game.
     *
     * @param projectile projectile to add
     */
    public void addPlayerProjectile(PlayerProjectile projectile) {
        playerProjectiles.add(projectile);
    }

    /**
     * Adds an enemy projectile to the game.
     *
     * @param projectile projectile to add
     */
    public void addEnemyProjectile(EnemyProjectile projectile) {
        enemyProjectiles.add(projectile);
    }

    /**
     * Adds an explosion effect to the game.
     *
     * @param explosion explosion to add
     */
    public void addExplosion(Explosion explosion) {
        explosions.add(explosion);
    }

    public ArrayList<PlayerProjectile> getPlayerProjectiles() {
        return playerProjectiles;
    }

    public ArrayList<EnemyProjectile> getEnemyProjectiles() {
        return enemyProjectiles;
    }

    public ArrayList<Explosion> getExplosions() {
        return explosions;
    }

    /**
     * Clears all active projectiles and explosions.
     */
    public void reset() {
        playerProjectiles.clear();
        enemyProjectiles.clear();
        explosions.clear();
    }
}