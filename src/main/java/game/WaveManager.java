package game;

import java.util.ArrayList;
import java.util.Properties;

/**
 * Manages enemy waves and powerup spawning.
 * Responsible for loading, updating, and
 * progressing through waves.
 */
public class WaveManager {
    private final Properties gameProps;

    private final ArrayList<Enemy> enemies;
    private final ArrayList<PowerUp> powerUps;

    private int currentWave;
    private int maxWave;
    private int frameCount;

    private boolean waveJustCompleted;

    /**
     * Creates a wave manager and initialises
     * wave data and gameplay collections.
     *
     * @param gameProps game configuration properties
     */
    public WaveManager(Properties gameProps) {
        this.gameProps = gameProps;
        this.enemies = new ArrayList<>();
        this.powerUps = new ArrayList<>();

        this.currentWave = 1;
        this.frameCount = 0;

        calculateMaxWave();
        loadCurrentWave();
    }

    /**
     * Updates all enemies and powerups
     * in the current wave.
     *
     * @param timeScale current game timescale
     */
    public void update(double timeScale) {
        waveJustCompleted = false;
        frameCount++;

        for (Enemy enemy : enemies) {
            enemy.tryActivate(frameCount);
            enemy.update(timeScale);
        }

        for (PowerUp powerUp : powerUps) {
            powerUp.tryActivate(frameCount);
            powerUp.update(timeScale);
        }

        checkWaveCompletion();
    }

    /**
     * Draws all active enemies and powerups.
     */
    public void draw() {
        for (Enemy enemy : enemies) {
            enemy.draw();
        }

        for (PowerUp powerUp : powerUps) {
            powerUp.draw();
        }
    }

    /**
     * Loads all enemies and powerups
     * for the current wave.
     */
    private void loadCurrentWave() {
        enemies.clear();
        powerUps.clear();
        frameCount = 0;
        loadEnemiesForWave(currentWave);
        loadPowerUpsForWave(currentWave);
    }

    /**
     * Calculates the total number of waves
     * defined in the properties file.
     */
    private void calculateMaxWave() {
        int wave = 0;
        while(gameProps.containsKey("wave." + (wave + 1) + ".enemy.0.type")) {
            wave ++;
        }
        maxWave = wave;
    }

    /**
     * Loads all enemies belonging
     * to the specified wave.
     *
     * @param waveNumber wave number to load
     */
    private void loadEnemiesForWave(int waveNumber) {
        int enemyIndex = 0;

        while (true) {
            String prefix = "wave." + waveNumber + ".enemy." + enemyIndex;

            if (!gameProps.containsKey(prefix + ".type")) {
                break;
            }

            String type = gameProps.getProperty(prefix + ".type");

            int arrivalTime = Integer.parseInt(
                    gameProps.getProperty(prefix + ".arrivalTime")
            );

            double posX = Double.parseDouble(
                    gameProps.getProperty(prefix + ".posX")
            );

            double movementSpeed = Double.parseDouble(
                    gameProps.getProperty(prefix + ".movementSpeed")
            );

            Enemy enemy = createEnemy(type, posX, arrivalTime, movementSpeed);

            if (enemy != null) {
                enemies.add(enemy);
            }

            enemyIndex++;
        }
    }

    /**
     * Creates an enemy based on the given type.
     *
     * @param type enemy type
     * @param posX enemy x-coordinate
     * @param arrivalTime frame when the enemy appears
     * @param movementSpeed enemy movement speed
     * @return created enemy object
     */
    private Enemy createEnemy(String type,
                              double posX,
                              int arrivalTime,
                              double movementSpeed) {

        String image = gameProps.getProperty("enemy." + type + ".image");

        int scoreValue = Integer.parseInt(
                gameProps.getProperty("score.destroyedEnemy." + type)
        );

        if (type.equals("regular")) {
            return new RegularEnemy(
                    posX,
                    0,
                    movementSpeed,
                    image,
                    arrivalTime,
                    scoreValue
            );
        }

        if (type.equals("strafing")) {
            return new StrafingEnemy(
                    posX,
                    0,
                    movementSpeed,
                    image,
                    arrivalTime,
                    scoreValue
            );
        }

        if (type.equals("shooting")) {
            int firingRate = Integer.parseInt(
                    gameProps.getProperty("enemy.shooting.firingRate")
            );

            String enemyProjectile = gameProps.getProperty("enemyProjectile.image");

            double projectileSpeed = Double.parseDouble(
                    gameProps.getProperty("enemyProjectile.movementSpeed")
            );

            return new ShootingEnemy(
                    posX,
                    0,
                    movementSpeed,
                    image,
                    arrivalTime,
                    scoreValue,
                    firingRate,
                    enemyProjectile,
                    projectileSpeed
            );
        }
        return null;
    }

    /**
     * Loads all powerups belonging
     * to the specified wave.
     *
     * @param waveNumber wave number to load
     */
    private void loadPowerUpsForWave(int waveNumber) {
        int powerUpIndex = 0;

        while (true) {
            String prefix = "wave." + waveNumber + ".powerup." + powerUpIndex;

            if (!gameProps.containsKey(prefix + ".type")) {
                break;
            }

            String type = gameProps.getProperty(prefix + ".type");

            int arrivalTime = Integer.parseInt(
                    gameProps.getProperty(prefix + ".arrivalTime")
            );

            double posX = Double.parseDouble(
                    gameProps.getProperty(prefix + ".posX")
            );

            PowerUp powerUp = createPowerUp(type, posX, arrivalTime);

            if (powerUp != null) {
                powerUps.add(powerUp);
            }

            powerUpIndex++;
        }
    }

    /**
     * Creates a powerup based on the given type.
     *
     * @param type powerup type
     * @param posX powerup x-coordinate
     * @param arrivalTime frame when the powerup appears
     * @return created powerup object
     */
    private PowerUp createPowerUp(String type,
                                  double posX,
                                  int arrivalTime) {

        String image = gameProps.getProperty("powerup." + type + ".image");

        double movementSpeed = Double.parseDouble(
                gameProps.getProperty("powerup." + type + ".movementSpeed")
        );

        if (type.equals("shield")) {
            int duration = Integer.parseInt(
                    gameProps.getProperty("powerup.shield.duration")
            );

            return new ShieldPowerUp(
                    posX,
                    0, image,
                    movementSpeed,
                    arrivalTime,
                    duration
            );
        }

        if (type.equals("life")) {
            return new GetLifePowerUp(
                    posX,
                    0, image,
                    movementSpeed,
                    arrivalTime
            );
        }

        if (type.equals("cooldown")) {
            int duration = Integer.parseInt(
                    gameProps.getProperty("powerup.cooldown.duration")
            );

            return new CooldownPowerUp(
                    posX,
                    0, image,
                    movementSpeed,
                    arrivalTime,
                    duration
            );
        }

        if (type.equals("engine")) {
            int duration = Integer.parseInt(
                    gameProps.getProperty("powerup.engine.duration")
            );

            return new EnginePowerUp(
                    posX,
                    0, image,
                    movementSpeed,
                    arrivalTime,
                    duration
            );
        }

        return null;
    }

    /**
     * Removes destroyed enemies and collected powerups.
     */
    public void removeInactiveObjects() {
        enemies.removeIf(enemy -> enemy.isDestroyed());
        powerUps.removeIf(powerUp -> powerUp.isHit());
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    public ArrayList<PowerUp> getPowerUps() {
        return powerUps;
    }

    public int getCurrentWave() {
        return currentWave;
    }

    public int getFrameCount() {
        return frameCount;
    }

    /**
     * Resets wave progression and reloads
     * the first wave.
     */
    public void reset() {
        currentWave = 1;
        frameCount = 0;
        loadCurrentWave();
    }

    /**
     * Checks whether all waves have been completed.
     *
     * @return true if all waves are complete
     */
    public boolean isAllWavesComplete() {
        return maxWave > 0 && currentWave == maxWave && enemies.isEmpty();
    }

    /**
     * Checks whether the current wave has been completed
     * and loads the next wave if available.
     */
    private void checkWaveCompletion() {
        if (enemies.isEmpty() && currentWave < maxWave) {
            waveJustCompleted = true;
            currentWave++;
            loadCurrentWave();
        }
    }

    /**
     * Checks whether a wave was completed
     * during the current update cycle.
     *
     * @return true if a wave was just completed
     */
    public boolean isWaveJustCompleted() {
        return waveJustCompleted;
    }

    /**
     * Immediately skips to the next wave.
     * Clears all remaining enemies and powerups
     * if the final wave has already been reached.
     */
    public void skipToNextWave() {
        if (currentWave < maxWave) {
            currentWave++;
            loadCurrentWave();
        } else {
            enemies.clear();
            powerUps.clear();
        }
    }
}