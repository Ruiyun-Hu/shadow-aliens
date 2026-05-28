package game;

import bagel.Input;
import bagel.Image;
import bagel.Keys;

import static game.ShadowAliens.gameProps;
import static game.ShadowAliens.timeScale;

/**
 * Represents the player controlled ship.
 * Handles movement, shooting, lives, cooldowns,
 * and invincibility states.
 */
public class Player extends GameObject{
    private final double initialX;
    private final double initialY;

    private double speed;
    private final double initialSpeed;

    private int lives;
    private final int initialLives;

    private boolean powerUpInvincible;
    private boolean hitInvincible;
    private boolean manualInvincible;
    private final Image invincibleImage;

    private double shootCoolDown;
    private final double initialShootCoolDown;
    private double coolTime;

    private double hitInvincibleTimer;
    private double activePowerUpTimer;

    private final double projectileSpeed;
    private final String playerProjectile;

    private final int hitInvincibilityTime;

    /**
     * Creates the player spaceship with movement,
     * shooting, cooldown, and invincibility properties.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param initialSpeed initial movement speed
     * @param initialLives initial number of lives
     * @param playerSpaceship player image path
     * @param projectileSpeed player projectile speed
     * @param playerProjectile projectile image path
     * @param initialShootCoolDown initial shooting cooldown
     * @param invincibleImage invincibility overlay image path
     */
    public Player(double x, double y, double initialSpeed, int initialLives, String playerSpaceship,
                  double projectileSpeed, String playerProjectile,
                  int initialShootCoolDown, String invincibleImage) {
        super(x, y, playerSpaceship);

        this.initialX = x;
        this.initialY = y;

        this.speed = initialSpeed;
        this.initialSpeed = initialSpeed;

        this.lives = initialLives;
        this.initialLives = initialLives;

        this.projectileSpeed = projectileSpeed;
        this.playerProjectile = playerProjectile;

        this.shootCoolDown = (double)initialShootCoolDown;
        this.initialShootCoolDown = (double)initialShootCoolDown;
        this.coolTime = 0;

        this.powerUpInvincible = false;
        this.hitInvincible = false;
        this.manualInvincible = false;
        this.invincibleImage = new Image(invincibleImage);
        this.hitInvincibilityTime = Integer.parseInt(gameProps.getProperty("player.hitInvincibilityTime"));

        this.activePowerUpTimer = 0;
    }

    /**
     * Updates player movement, cooldowns,
     * and invincibility timers.
     *
     * @param input keyboard input for the current frame
     * @param timeScale current game timescale
     */
    public void update(Input input, double timeScale) {
        if (!active) {
            return;
        }

        updateTimers();

        if (input.isDown(Keys.A)) {
            x -= speed * timeScale;
        }
        if (input.isDown(Keys.D)) {
            x += speed * timeScale;
        }

        keepInsideScreen();

        if (coolTime > 0) {
            coolTime -= timeScale;
        }
    }

    /**
     * Empty override because player updates
     * require keyboard input.
     *
     * @param timeScale current game timescale
     */
    @Override
    public void update(double timeScale) {
        // Player needs Input, so use update(Input input, double timeScale).
    }

    /**
     * Draws the player spaceship and
     * invincibility overlay if active.
     */
    @Override
    public void draw() {
        if (!active) {
            return;
        }
        image.draw(x, y);
        if (isInvincible()) {
            invincibleImage.draw(x, y);
        }
    }

    /**
     * Checks whether the player can shoot.
     *
     * @return true if the shooting cooldown is finished
     */
    public boolean canShoot(){
        return coolTime <= 0;
    }

    /**
     * Creates a projectile fired by the player.
     *
     * @return newly created player projectile
     */
    public PlayerProjectile shoot() {
        coolTime = shootCoolDown;
        return new PlayerProjectile(x, y - getHeight() / 2.0, projectileSpeed, playerProjectile);
    }

    /**
     * Keeps the player inside the screen boundaries.
     */
    private void keepInsideScreen() {
        double halfWidth = getWidth() / 2.0;

        if (x > ShadowAliens.screenWidth - halfWidth) {
            x = ShadowAliens.screenWidth - halfWidth;
        }

        if (x < halfWidth) {
            x = halfWidth;
        }
    }

    /**
     * Updates active powerup and invincibility timers.
     */
    private void updateTimers() {
        if (activePowerUpTimer > 0) {
            activePowerUpTimer -= timeScale;
            if (activePowerUpTimer <= 0) {
                resetActivePowerUp();
            }
        }

        if (hitInvincibleTimer > 0) {
            hitInvincibleTimer -= timeScale;
            if (hitInvincibleTimer <= 0) {
                hitInvincible = false;
            }
        }
    }

    /**
     * Activates temporary invincibility powerup.
     *
     * @param duration powerup duration in frames
     */
    public void activateInvincibility(int duration) {
        resetActivePowerUp();

        powerUpInvincible = true;
        activePowerUpTimer = duration;
    }

    /**
     * Activates temporary invincibility after being hit.
     */
    public void activateHitInvincibility() {
        hitInvincible = true;
        hitInvincibleTimer = hitInvincibilityTime;
    }

    /**
     * Activates the engine powerup effect.
     *
     * @param duration powerup duration in frames
     */
    public void activateEnginePowerUp(int duration) {
        resetActivePowerUp();

        speed = initialSpeed * 2;
        activePowerUpTimer = duration;
    }

    /**
     * Activates the cooldown reduction powerup effect.
     *
     * @param duration powerup duration in frames
     */
    public void activateCooldownPowerUp(int duration) {
        resetActivePowerUp();

        shootCoolDown = Math.max(1, initialShootCoolDown / 3);
        activePowerUpTimer = duration;
    }

    /**
     * Adds one life to the player if below
     * the maximum starting lives.
     */
    public void addLife() {
        if (lives < initialLives) {
            lives++;
        }
    }

    /**
     * Resets all temporary powerup effects.
     */
    private void resetActivePowerUp() {
        powerUpInvincible = false;
        speed = initialSpeed;
        shootCoolDown = initialShootCoolDown;
        activePowerUpTimer = 0;
    }

    /**
     * Toggles manual invincibility mode.
     */
    public void switchInvincibility() {
        manualInvincible = !manualInvincible;
    }

    public int getLives() {
        return lives;
    }

    /**
     * Reduces the player's remaining lives by one.
     */
    public void loseLife() {
        if (isInvincible()) {
            return;
        }
        lives--;
        if (lives <= 0) {
            deactivate();
        }
    }

    /**
     * Checks whether the player is currently invincible.
     *
     * @return true if any invincibility state is active
     */
    public boolean isInvincible() {
        return powerUpInvincible || hitInvincible || manualInvincible;
    }

    public boolean isPowerUpInvincible() {
        return powerUpInvincible;
    }

    public boolean isHitInvincible() {
        return hitInvincible;
    }

    /**
     * Resets the player to its initial state.
     */
    public void reset() {

        x = initialX;
        y = initialY;

        speed = initialSpeed;

        lives = initialLives;

        coolTime = 0;

        hitInvincible = false;
        hitInvincibleTimer = 0;

        powerUpInvincible = false;
        activePowerUpTimer = 0;

        manualInvincible = false;

        shootCoolDown = initialShootCoolDown;

        active = true;
    }
}
