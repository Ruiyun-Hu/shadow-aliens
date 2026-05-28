package game;

import bagel.Image;

/**
 * Represents a generic visible game entity.
 * Provides shared position, drawing,
 * activation, and collision behaviour.
 */
public abstract class GameObject implements Drawable, Collidable {

    protected double x;
    protected double y;
    protected Image image;
    protected boolean active;

    /**
     * Creates a game object with a position
     * and display image.
     *
     * @param x initial x-coordinate
     * @param y initial y-coordinate
     * @param image image path
     */
    public GameObject(double x, double y, String image) {
        this.x = x;
        this.y = y;
        this.image = new Image(image);
        this.active = true;
    }

    /**
     * Updates the object state using the current
     * game timescale.
     *
     * @param timeScale current game timescale
     */
    public abstract void update(double timeScale);

    /**
     * Draws the object image when the object is active.
     */
    @Override
    public void draw() {
        if (active) {
            image.draw(x, y);
        }
    }

    /**
     * Checks whether this object collides
     * with another collidable object.
     *
     * @param other another collidable object
     * @return true if the objects collide
     */
    @Override
    public boolean collidesWith(Collidable other) {

        if (!this.active || !other.isActive()) {
            return false;
        }

        double left1 = this.x - getWidth() / 2.0;
        double right1 = this.x + getWidth() / 2.0;
        double top1 = this.y - getHeight() / 2.0;
        double bottom1 = this.y + getHeight() / 2.0;

        double left2 = other.getX() - other.getWidth() / 2.0;
        double right2 = other.getX() + other.getWidth() / 2.0;
        double top2 = other.getY() - other.getHeight() / 2.0;
        double bottom2 = other.getY() + other.getHeight() / 2.0;

        return right1 >= left2 && right2 >= left1 && bottom1 >= top2 && bottom2 >= top1;
    }

    @Override
    public double getX() {
        return x;
    }

    @Override
    public double getY() {
        return y;
    }

    @Override
    public double getWidth() {
        return image.getWidth();
    }

    @Override
    public double getHeight() {
        return image.getHeight();
    }

    @Override
    public boolean isActive() {
        return active;
    }

    /**
     * Deactivates the object.
     */
    public void deactivate() {
        active = false;
    }

    /**
     * Activates the object.
     */
    public void activate() {
        active = true;
    }
}