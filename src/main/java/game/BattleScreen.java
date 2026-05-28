package game;

import bagel.Input;
import bagel.Keys;
import bagel.Font;
import bagel.Image;

import static game.ShadowAliens.gameProps;

/**
 * Represents the main gameplay screen.
 * Handles gameplay updates, drawing,
 * and battle state management.
 */
public class BattleScreen implements Screen {
    private final ShadowAliens game;
    private final Player player;

    private final WaveManager waveManager;
    private final ScoreManager scoreManager;
    private final CollisionManager collisionManager;
    private final ProjectileManager projectileManager;

    private final Font uiFont;
    private final Image lifeImage;

    private final String scoreText;
    private final double scoreX;
    private final double scoreY;

    private final String waveText;
    private final double waveX;
    private final double waveY;

    private final double livesStartX;
    private final double livesY;
    private final double livesGap;

    /**
     * Creates the main battle gameplay screen and initialises
     * all managers, UI resources, and shared game objects.
     *
     * @param game main game controller
     * @param player player object shared between screens
     */
    public BattleScreen(ShadowAliens game, Player player) {
        this.game = game;
        this.player = player;
        this.scoreManager = new ScoreManager();
        this.waveManager = new WaveManager(gameProps);
        this.projectileManager = new ProjectileManager();
        this.collisionManager = new CollisionManager(player, waveManager, scoreManager, projectileManager);
        uiFont = new Font(
                gameProps.getProperty("text.font"),
                Integer.parseInt(gameProps.getProperty("text.size"))
        );

        lifeImage = new Image(gameProps.getProperty("playerLives.image"));

        scoreText = gameProps.getProperty("score.text");
        String[] scorePos = gameProps.getProperty("score.pos").split(",");
        scoreX = Double.parseDouble(scorePos[0]);
        scoreY = Double.parseDouble(scorePos[1]);

        waveText = gameProps.getProperty("wave.text");
        String[] wavePos = gameProps.getProperty("wave.pos").split(",");
        waveX = Double.parseDouble(wavePos[0]);
        waveY = Double.parseDouble(wavePos[1]);

        String[] livesPos = gameProps.getProperty("playerLives.startPosition").split(",");
        livesStartX = Double.parseDouble(livesPos[0]);
        livesY = Double.parseDouble(livesPos[1]);

        livesGap = Double.parseDouble(gameProps.getProperty("playerLives.gap"));
    }

    /**
     * Updates all ongoing objects during the battle,
     * including the player, enemies, projectiles,
     * collisions, wave progression, and win or loss checks.
     *
     * @param input keyboard input for the current frame
     */
    @Override
    public void update(Input input) {
        double timeScale = ShadowAliens.timeScale;

        if (input.wasPressed(Keys.N)) {
            scoreManager.addWaveCompletedScore();
            waveManager.skipToNextWave();
            projectileManager.reset();
            return;
        }

        player.update(input, timeScale);
        waveManager.update(timeScale);

        handlePlayerShooting(input);
        handleEnemyShooting();

        projectileManager.update(timeScale);

        collisionManager.handleCollisions();

        waveManager.removeInactiveObjects();
        projectileManager.removeInactiveObjects();


        if (waveManager.isWaveJustCompleted()) {
            scoreManager.addWaveCompletedScore();
        }

        if (player.getLives() <= 0) {
            game.endGame(false);
            return;
        }

        if (waveManager.isAllWavesComplete()) {
            game.endGame(true);
            return;
        }

        draw();
    }

    /**
     * Handles player shooting input and adds a new
     * player projectile when the player is able to shoot.
     *
     * @param input keyboard input for the current frame
     */
    private void handlePlayerShooting(Input input) {
        if (input.wasPressed(Keys.SPACE) && player.canShoot()) {
            projectileManager.addPlayerProjectile(player.shoot());
        }
    }

    /**
     * Handles shooting behaviour for all shooting enemies
     * and adds their projectiles to the projectile manager.
     */
    private void handleEnemyShooting() {
        for (Enemy enemy : waveManager.getEnemies()) {
            if (enemy instanceof ShootingEnemy shootingEnemy && shootingEnemy.shouldShoot(waveManager.getFrameCount())) {
                projectileManager.addEnemyProjectile(
                        shootingEnemy.shoot(waveManager.getFrameCount()));
            }
        }
    }


    /**
     * Draws all gameplay objects and battle UI elements
     * in the correct display order.
     */
    private void draw() {
        waveManager.draw();

        player.draw();

        projectileManager.draw();

        drawBattleUI();
    }

    public Player getPlayer() {
        return player;
    }

    /**
     * Resets the battle screen and all gameplay managers
     * to their initial state.
     */
    public void reset() {
        player.reset();
        waveManager.reset();
        scoreManager.reset();
        projectileManager.reset();
    }

    /**
     * Draws battle UI elements including the score,
     * current wave number, and remaining player lives.
     */
    private void drawBattleUI() {
        uiFont.drawString(scoreText + " " + scoreManager.getScore(), scoreX, scoreY);

        uiFont.drawString(waveText + " " + waveManager.getCurrentWave(), waveX, waveY);

        for (int i = 0; i < player.getLives(); i++) {
            lifeImage.draw(livesStartX + i * livesGap, livesY);
        }
    }
}