/**
 * Represents the bird entity in the Flappy Bird game.
 * Handles the bird's movement and position within the game.
 */
public class Bird {
    /** The current y-coordinate of the bird */
    private double y;
    
    /** The vertical velocity of the bird */
    private double velocity;
    
    /** The acceleration due to gravity */
    private static final double GRAVITY = 0.5;
    
    /** The upward force applied when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The bird's width */
    private static final int WIDTH = 30;
    
    /** The bird's height */
    private static final int HEIGHT = 30;

    /**
     * Constructs a new Bird with default position and velocity.
     */
    public Bird() {
        this.y = 250.0;
        this.velocity = 0.0;
    }

    /**
     * Updates the bird's position based on physics.
     * Applies gravity to the bird's velocity and updates its position.
     */
    public void move() {
        velocity += GRAVITY;
        y += velocity;
    }

    /**
     * Makes the bird flap upward.
     * Resets the bird's vertical velocity to a positive value.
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
     * Sets the y-coordinate of the bird.
     *
     * @param y the new y-coordinate
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Gets the current vertical velocity of the bird.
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
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bird.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}