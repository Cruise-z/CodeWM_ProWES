/**
 * Represents the bird in the Flappy Bird game.
 * This class handles the bird's movement and position.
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
    private static final int WIDTH = 34;
    
    /** The bird's height for collision detection. */
    private static final int HEIGHT = 24;
    
    /**
     * Creates a new Bird instance at the specified initial position.
     * 
     * @param initialYPosition The initial y-coordinate of the bird
     */
    public Bird(double initialYPosition) {
        this.yPosition = initialYPosition;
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
     * Makes the bird flap upward.
     */
    public void flap() {
        yVelocity = FLAP_FORCE;
    }
    
    /**
     * Gets the current y-coordinate of the bird.
     * 
     * @return The y-coordinate of the bird
     */
    public double getYPosition() {
        return yPosition;
    }
    
    /**
     * Gets the current y-velocity of the bird.
     * 
     * @return The y-velocity of the bird
     */
    public double getYVelocity() {
        return yVelocity;
    }
    
    /**
     * Gets the width of the bird for collision detection.
     * 
     * @return The width of the bird
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bird for collision detection.
     * 
     * @return The height of the bird
     */
    public int getHeight() {
        return HEIGHT;
    }
}