package game;

/**
 * Represents an object that can participate
 * in collision detection.
 */
public interface Collidable {

    double getX();

    double getY();

    double getWidth();

    double getHeight();

    boolean isActive();

    boolean collidesWith(Collidable other);
}