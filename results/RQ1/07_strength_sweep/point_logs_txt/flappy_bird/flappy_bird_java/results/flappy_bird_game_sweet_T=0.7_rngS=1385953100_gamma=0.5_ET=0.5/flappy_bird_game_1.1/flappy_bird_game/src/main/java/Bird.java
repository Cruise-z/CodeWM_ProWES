/**
 * Represents the bird in the Flappy Bird game.
 * Handles the bird's movement and position.
 */
public class Bird {
    
    /** The current y-coordinate of the bird */
    private double yPosition;
    
    /** The current y-velocity of the bird */
    private double yVelocity;
    
    /** The gravity applied to the bird */
    private static final double GRAVITY = 0.5;
    
    /** The upward force when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The initial y-position of the bird */
    private static final double INITIAL_Y_POSITION = 250.0;
    
    /**
     * Creates a new bird instance at the initial position.
     */
    public Bird() {
        this.yPosition = INITIAL_Y_POSITION;
        this.yVelocity = 0.0;
    }
    
    /**
     * Updates the bird's position based on physics.
     * Applies gravity and updates position.
     */
    public void move() {
        // Apply gravity
        yVelocity += GRAVITY;
        
        // Update position
        yPosition += yVelocity;
    }
    
    /**
     * Makes the bird flap upward.
     * Resets the vertical velocity to create upward motion.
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
     * Sets the y-coordinate of the bird.
     * 
     * @param yPosition The new y-coordinate
     */
    public void setYPosition(double yPosition) {
        this.yPosition = yPosition;
    }
    
    /**
     * Gets the current y-velocity of the bird.
     * 
     * @return The y-velocity of the bird
     */
    public double getYVelocity() {
        return yVelocity;
    }
}