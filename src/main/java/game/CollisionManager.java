package game;


import static game.ShadowAliens.gameProps;

/**
 * Handles all gameplay collision detection
 * and collision outcomes between game objects.
 */
public class CollisionManager {
    private final Player player;
    private final WaveManager waveManager;
    private final ScoreManager scoreManager;
    private final ProjectileManager projectileManager;

    /**
     * Creates a collision manager responsible for
     * handling all gameplay collision interactions.
     *
     * @param player player object
     * @param waveManager manages enemies and powerups
     * @param scoreManager manages score updates
     * @param projectileManager manages projectiles and explosions
     */
    public CollisionManager(Player player,
                            WaveManager waveManager,
                            ScoreManager scoreManager,
                            ProjectileManager projectileManager) {
        this.player = player;
        this.scoreManager = scoreManager;
        this.waveManager = waveManager;
        this.projectileManager = projectileManager;
    }

    /**
     * Handles all collision behaviors during the battle screen
     */
    public void handleCollisions() {
        handlePlayerProjectileEnemyCollisions();
        handleProjectileProjectileCollisions();
        handleEnemyProjectilePlayerCollisions();
        handleEnemyPlayerCollisions();
        handlePowerUpPlayerCollisions();
    }

    /**
     * Handles the collision between player's projectile and the enemies
     */
    private void handlePlayerProjectileEnemyCollisions() {
        for (PlayerProjectile projectile : projectileManager.getPlayerProjectiles()) {
            for (Enemy enemy : waveManager.getEnemies()) {
                if (projectile.collidesWith(enemy)) {
                    projectile.deactivate();
                    enemy.deactivate();

                    scoreManager.addEnemyScore(enemy.getScoreValue());

                    projectileManager.getExplosions().add(new Explosion(
                            enemy.getX(),
                            enemy.getY(),
                            gameProps.getProperty("explosion.large.image"),
                            Integer.parseInt(gameProps.getProperty("explosion.large.duration"))));
                }
            }
        }
    }

    /**
     * Handles the collision between enemy's projectile and player spaceship
     */
    private void handleEnemyProjectilePlayerCollisions() {
        for (EnemyProjectile projectile : projectileManager.getEnemyProjectiles()) {
            if (projectile.collidesWith(player)) {
                projectile.deactivate();
                if (!player.isHitInvincible() && !player.isPowerUpInvincible()) {
                    scoreManager.deductHitPenalty();
                }
                if (!player.isInvincible()) {
                    player.loseLife();
                    player.activateHitInvincibility();
                }
                projectileManager.addExplosion(new Explosion(
                        projectile.getX(),
                        projectile.getY(),
                        gameProps.getProperty("explosion.small.image"),
                        Integer.parseInt(gameProps.getProperty("explosion.small.duration"))));
            }
        }
    }

    /**
     * Handles the collision between enemy and player spaceship
     */
    private void handleEnemyPlayerCollisions() {
        for (Enemy enemy : waveManager.getEnemies()) {
            if (enemy.collidesWith(player)) {
                enemy.deactivate();
                if (!player.isHitInvincible() && !player.isPowerUpInvincible()) {
                    scoreManager.deductHitPenalty();
                }
                if (!player.isInvincible()) {
                    player.loseLife();
                    player.activateHitInvincibility();
                }
                projectileManager.addExplosion(new Explosion(
                        enemy.getX(),
                        enemy.getY(),
                        gameProps.getProperty("explosion.large.image"),
                        Integer.parseInt(gameProps.getProperty("explosion.large.duration"))
                ));
            }
        }
    }

    /**
     * Handles the collision between player's projectile and enemy's projectile
     */
    private void handleProjectileProjectileCollisions() {
        for (EnemyProjectile enemyProjectile : projectileManager.getEnemyProjectiles()) {
            for (PlayerProjectile playerProjectile : projectileManager.getPlayerProjectiles()) {

                if (enemyProjectile.collidesWith(playerProjectile)) {
                    enemyProjectile.deactivate();
                    playerProjectile.deactivate();

                    scoreManager.addHitProjectileScore();

                    projectileManager.addExplosion(new Explosion(
                            enemyProjectile.getX(),
                            enemyProjectile.getY(),
                            gameProps.getProperty("explosion.small.image"),
                            Integer.parseInt(gameProps.getProperty("explosion.small.duration"))
                    ));
                }
            }
        }
    }

    /**
     * Handles the collision between powerUp and the player spaceship
     */
    private void handlePowerUpPlayerCollisions() {
        for (PowerUp powerUp : waveManager.getPowerUps()) {
            if (powerUp.collidesWith(player)) {
                scoreManager.addGotPowerUpScore();
                powerUp.apply(player);
            }
        }
    }
}
