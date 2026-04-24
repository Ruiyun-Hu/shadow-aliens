package game;

import bagel.Image;

public class Explosion {
    private double x;
    private double y;
    private Image image;
    private boolean existed;
    private int duration;

    public Explosion(double x, double y, String explosion, int duration) {
        this.x = x;
        this.y = y;
        this.image = new Image(explosion);
        this.duration = duration;
        this.existed = true;
    }
    public void update(double timescale) {
        if (!existed) {
            return;
        }
        duration -= timescale;

        if (duration <= 0) {
            existed = false;
        }
    }
    public void draw() {
        if (existed) {
            image.draw(x, y);
        }
    }
    public boolean Existed() {
        return existed;
    }
}



