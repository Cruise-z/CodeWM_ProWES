/**
 * Represents the bird in the Flappy Bird game.
 * This class handles the bird's movement and position.
 */
public class Bird {
    /** The current y-coordinate of the bird */
    private double y;
    
    /** The vertical velocity of the bird */
    private double velocity;
    
    /** The gravity constant applied to the bird */
    private static final double GRAVITY = 0.5;
    
    /** The upward force when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The bird's width */
    private static final double WIDTH = 30.0;
    
    /** The bird's height */
    private static final double HEIGHT = 30.0;

    /**
     * Creates a new bird at the specified starting position.
     */
    public Bird() {
        this.y = 250.0;
        this.velocity = 0.0;
    }

    /**
     * Updates the bird's position based on physics.
     */
    public void move() {
        velocity += GRAVITY;
        y += velocity;
    }

    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        velocity = FLAP_FORCE;
    }

    /**
     * Gets the current y-coordinate of the bird.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the current velocity of the bird.
     *
     * @return the velocity
     */
    public double getVelocity() {
        return velocity;
    }

    /**
     * Gets the width of the bird.
     *
     * @return the width
     */
    public double getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bird.
     *
     * @return the height
     */
    public double getHeight() {
        return HEIGHT;
    }
}