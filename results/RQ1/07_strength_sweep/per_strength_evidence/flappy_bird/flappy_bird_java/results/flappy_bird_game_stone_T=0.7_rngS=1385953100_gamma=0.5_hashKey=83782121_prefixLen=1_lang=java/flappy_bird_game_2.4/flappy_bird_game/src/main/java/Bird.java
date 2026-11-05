/**
 * Represents the bird entity in the Flappy Bird game.
 * Handles the bird's movement and position within the game.
 */
public class Bird {
    /** The current y-coordinate of the bird. */
    private double y;
    
    /** The vertical velocity of the bird. */
    private double velocity;
    
    /** The acceleration due to gravity. */
    private static final double GRAVITY = 0.5;
    
    /** The upward force applied when the bird flaps. */
    private static final double FLAP_FORCE = -8.0;
    
    /** The bird's width for collision detection. */
    private static final int WIDTH = 30;
    
    /** The bird's height for collision detection. */
    private static final int HEIGHT = 30;

    /**
     * Creates a new Bird instance at the starting position.
     */
    public Bird() {
        this.y = 250.0;
        this.velocity = 0.0;
    }

    /**
     * Updates the bird's position based on physics.
     * Applies gravity to simulate falling motion.
     */
    public void move() {
        velocity += GRAVITY;
        y += velocity;
    }

    /**
     * Makes the bird flap upward.
     * Resets the vertical velocity to create upward motion.
     */
    public void flap() {
        velocity = FLAP_FORCE;
    }

    /**
     * Gets the current y-coordinate of the bird.
     *
     * @return The y-coordinate of the bird
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the bird's width for collision detection.
     *
     * @return The width of the bird
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the bird's height for collision detection.
     *
     * @return The height of the bird
     */
    public int getHeight() {
        return HEIGHT;
    }
}