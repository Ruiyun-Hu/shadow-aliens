package game;

import static game.ShadowAliens.gameProps;

/**
 * Manages score updates and score-related
 * gameplay rewards and penalties.
 */
public class ScoreManager {
    private int score;
    private final int scoreGotHit;
    private final int scoreHitProjectile;
    private final int scoreGotPowerUp;
    private final int scoreWaveCompleted;

    /**
     * Creates a score manager and initialises
     * all score values from the properties file.
     */
    public ScoreManager() {
        this.score = 0;
        this.scoreGotHit = Integer.parseInt(gameProps.getProperty("score.gotHit"));
        this.scoreHitProjectile = Integer.parseInt(gameProps.getProperty("score.hitProjectile"));
        this.scoreGotPowerUp = Integer.parseInt(gameProps.getProperty("score.gotPowerup"));
        this.scoreWaveCompleted = Integer.parseInt(gameProps.getProperty("score.waveCompleted"));
    }

    /**
     * Adds score gained from destroying an enemy.
     *
     * @param value score value awarded
     */
    public void addEnemyScore(int value) {
        score += value;
    }

    /**
     * Adds score gained from collecting a powerup.
     */
    public void addGotPowerUpScore() {
        score += scoreGotPowerUp;
    }

    /**
     * Adds score gained from destroying
     * an enemy projectile.
     */
    public void addHitProjectileScore() {
        score += scoreHitProjectile;
    }

    /**
     * Adds score awarded for completing a wave.
     */
    public void addWaveCompletedScore() {
        score += scoreWaveCompleted;
    }

    /**
     * Deducts score when the player is hit.
     * Score cannot go below zero.
     */
    public void deductHitPenalty() {
        score -= scoreGotHit;

        if (score < 0) {
            score = 0;
        }
    }

    public int getScore() {
        return score;
    }

    /**
     * Resets the score to its initial value.
     */
    public void reset() {
        score = 0;
    }
}