/**
 * Represents the bird entity in the Flappy Bird game.
 * Handles the bird's movement and position within the game.
 */
public class Bird {
    /** The current y-coordinate of the bird. */
    private double yPosition;
    
    /** The current vertical velocity of the bird. */
    private double velocity;
    
    /** The gravity applied to the bird. */
    private static final double GRAVITY = 0.5;
    
    /** The upward force when the bird flaps. */
    private static final double FLAP_FORCE = -8.0;
    
    /** The bird's width for collision detection. */
    private static final int WIDTH = 30;
    
    /** The bird's height for collision detection. */
    private static final int HEIGHT = 30;

    /**
     * Constructs a new Bird object at the initial position.
     */
    public Bird() {
        this.yPosition = 250.0;
        this.velocity = 0.0;
    }

    /**
     * Updates the bird's position based on physics.
     * Applies gravity and updates the position accordingly.
     */
    public void move() {
        velocity += GRAVITY;
        yPosition += velocity;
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
     * @return the y-coordinate of the bird
     */
    public double getYPosition() {
        return yPosition;
    }

    /**
     * Gets the bird's width for collision detection.
     *
     * @return the width of the bird
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the bird's height for collision detection.
     *
     * @return the height of the bird
     */
    public int getHeight() {
        return HEIGHT;
    }
}