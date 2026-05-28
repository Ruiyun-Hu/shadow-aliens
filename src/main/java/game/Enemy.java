package game;

import bagel.DrawOptions;

/**
 * Represents a generic enemy in the game.
 * Enemies move downward and can collide with
 * the player or projectiles.
 */
public abstract class Enemy extends GameObject {
    protected double speed;
    protected int arrivalTime;
    protected int scoreValue;
    protected boolean destroyed;

    /**
     * Creates an enemy with movement,
     * spawning, and scoring properties.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param speed enemy movement speed
     * @param enemy enemy image path
     * @param arrivalTime frame when the enemy appears
     * @param scoreValue score gained when destroyed
     */
    public Enemy(double x, double y, double speed, String enemy, int arrivalTime, int scoreValue) {
        super(x, y, enemy);
        this.speed = speed;
        this.active = false;
        this.destroyed = false;
        this.arrivalTime = arrivalTime;
        this.scoreValue = scoreValue;
    }

    /**
     * Draws the enemy with a rotated image
     * when the enemy is active.
     */
    @Override
    public void draw() {
        if (active) {
            DrawOptions options = new DrawOptions();
            options.setRotation(Math.toRadians(90));
            image.draw(x, y, options);
        }
    }

    /**
     * Activates the enemy once the current frame
     * reaches the enemy arrival time.
     *
     * @param frameCount current frame count
     */
    public void tryActivate(int frameCount) {
        if (frameCount >= arrivalTime) {
            active = true;
        }
    }

    /**
     * Updates enemy movement and removes the enemy
     * once it leaves the screen.
     *
     * @param timeScale current game timescale
     */
    @Override
    public void update(double timeScale) {

        if (!active) {
            return;
        }

        y += speed * timeScale;

        if (y > ShadowAliens.screenHeight + getHeight() / 2.0) {
            deactivate();
        }
    }

    /**
     * Deactivates and destroys the enemy.
     */
    @Override
    public void deactivate() {
        active = false;
        destroyed = true;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public int getScoreValue() {
        return scoreValue;
    }

    public double getArrivalTime() {
        return arrivalTime;
    }
}

