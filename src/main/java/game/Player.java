package game;

import bagel.Input;
import bagel.Image;
import bagel.Keys;



public class Player {
    private double x;
    private double y;
    private double speed;
    private int lives;
    private Image image;
    private double playerWidth ;
    public double projectileSpeed;
    public String playerProjectile;
    private int shootCoolDown;
    private int coolTime;

    private Projectile[] projectiles;
    private int projectileNumber;
    public Player(double x, double y, double speed, int lives, String playerSpaceship,
                  double projectileSpeed, String playerProjectile,
                  int shootCoolDown) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.lives = lives;
        this.image = new Image(playerSpaceship);
        this.projectileSpeed = projectileSpeed;
        this.playerProjectile = playerProjectile;
        this.playerWidth = image.getWidth();
        this.shootCoolDown = shootCoolDown;
        projectiles = new Projectile[100];
        projectileNumber = 0;
    }
    public void update(Input input, double timeScale) {
        if (input.isDown(Keys.A)) {
            x -= speed * timeScale;
        }
        if (input.isDown(Keys.D)) {
            x += speed * timeScale;
        }

        if (x > ShadowAliens.screenWidth - playerWidth / 2) {
            x = ShadowAliens.screenWidth - playerWidth / 2;
        }
        if (x < playerWidth / 2) {
            x = playerWidth / 2;
        }
        if (coolTime > 0) {
            coolTime--;
        }
        if (input.wasPressed(Keys.SPACE) && coolTime == 0) {
            shoot();
            coolTime = shootCoolDown;
        }
        for (int i = 0; i < projectileNumber; i++) {
            projectiles[i].update(timeScale);
        }
        removeProjectiles();
    }
    private void shoot() {
        if (projectileNumber < projectiles.length) {
            projectiles[projectileNumber] = new Projectile(x, y, projectileSpeed, playerProjectile);
            projectileNumber++;
        }
    }
    private void removeProjectiles() {
        int i = 0;
        while (i < projectileNumber) {
            if (projectiles[i].outOfScreen()) {
                projectiles[i] = projectiles[projectileNumber - 1];
                projectileNumber--;
            } else {
                i++;
            }
        }
    }
    public void draw() {
        image.draw(x, y);
        for (int i = 0; i < projectileNumber; i++) {
            projectiles[i].draw();
        }
    }
    public Projectile[] getProjectiles() {
        return projectiles;
    }
    public int getProjectileNumber() {
        return projectileNumber;
    }
    public int getLives() {
        return lives;
    }
    public void loseLife() {
        lives--;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double getWidth() {
        return image.getWidth();
    }
    public double getHeight() {
        return image.getHeight();
    }
}
