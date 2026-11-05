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
     * Constructs a new Bird instance at the specified initial position.
     *
     * @param initialY The initial y-coordinate of the bird
     */
    public Bird(double initialY) {
        this.y = initialY;
        this.velocity = 0.0;
    }

    /**
     * Updates the bird's position based on physics.
     * Applies gravity and updates the y-position accordingly.
     */
    public void move() {
        // Apply gravity
        velocity += GRAVITY;
        
        // Update position
        y += velocity;
    }

    /**
     * Makes the bird flap upward.
     * Resets the vertical velocity to create an upward motion.
     */
    public void flap() {
        velocity = FLAP_FORCE;
    }

    /**
     * Gets the current y-coordinate of the bird.
     *
     * @return The y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the current vertical velocity of the bird.
     *
     * @return The velocity
     */
    public double getVelocity() {
        return velocity;
    }

    /**
     * Gets the width of the bird.
     *
     * @return The width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bird.
     *
     * @return The height
     */
    public int getHeight() {
        return HEIGHT;
    }
}