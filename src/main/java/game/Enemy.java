package game;

import bagel.Image;
import bagel.DrawOptions;

public class Enemy {
    private double x;
    private double y;
    private double speed;
    private Image image;
    private boolean alive;
    private double enemyHeight;
    private int arrivalTime;


    public Enemy(double x, double speed, String enemy, int arrivalTime) {
        this.x = x;
        this.speed = speed;
        this.image = new Image(enemy);
        this.alive = false;
        this.y = -image.getHeight() / 2;
        this.enemyHeight =  image.getHeight();
        this.arrivalTime = arrivalTime;
    }
    public void update(double timeScale) {
        if (!alive) {
            return;
        }
        y += speed * timeScale;
    }
    public void draw() {
        if (alive) {
            DrawOptions options = new DrawOptions();
            options.setRotation(Math.toRadians(90));
            image.draw(x, y, options);
        }
    }
    public boolean outOfScreen() {
        if (y - enemyHeight / 2 > ShadowAliens.screenHeight) {
            return true;
        } else {
            return false;
        }
    }
    public boolean isAlive() {
        return alive;
    }
    public void appear() {
        alive = true;
    }
    public void destroyed() {
        alive = false;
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
    public double getArrivalTime() {
        return arrivalTime;
    }
}
