/**
 * Represents the bird entity in the Flappy Bird game.
 * This class handles the bird's movement and position within the game.
 */
public class Bird {
    
    /** The current y-coordinate of the bird. */
    private double yPosition;
    
    /** The current y-velocity of the bird. */
    private double yVelocity;
    
    /** The gravity applied to the bird. */
    private static final double GRAVITY = 0.5;
    
    /** The upward force applied when the bird flaps. */
    private static final double FLAP_FORCE = -8.0;
    
    /** The bird's width for collision detection. */
    private static final int WIDTH = 30;
    
    /** The bird's height for collision detection. */
    private static final int HEIGHT = 30;
    
    /**
     * Creates a new Bird instance with default starting position.
     */
    public Bird() {
        this.yPosition = 250.0;
        this.yVelocity = 0.0;
    }
    
    /**
     * Updates the bird's position based on its velocity and applies gravity.
     */
    public void move() {
        yVelocity += GRAVITY;
        yPosition += yVelocity;
    }
    
    /**
     * Makes the bird flap upward by applying an upward force.
     */
    public void flap() {
        yVelocity = FLAP_FORCE;
    }
    
    /**
     * Gets the current y-coordinate of the bird.
     *
     * @return the y-coordinate
     */
    public double getYPosition() {
        return yPosition;
    }
    
    /**
     * Gets the current y-velocity of the bird.
     *
     * @return the y-velocity
     */
    public double getYVelocity() {
        return yVelocity;
    }
    
    /**
     * Gets the width of the bird for collision detection.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bird for collision detection.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}