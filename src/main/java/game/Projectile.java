package game;

import bagel.Image;

public class Projectile {
    private double x;
    private double y;
    private double speed;
    private Image image;
    private double projectileHeight;
    private boolean outOfScreen;

    public Projectile(double x, double y, double speed, String playerProjectile) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.image = new Image(playerProjectile);
        this.projectileHeight = image.getHeight();
        this.outOfScreen = false;
    }
    public void update(double timeScale) {
        y -= speed * timeScale;
        if (y + image.getHeight() / 2.0 < 0) {
            outOfScreen = true;
        }
    }
    public boolean outOfScreen() {
        return outOfScreen;
    }
    public void setOutOfScreen(boolean outOfScreen) {
        this.outOfScreen = outOfScreen;
    }
    public void draw() {
        image.draw(x, y);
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
