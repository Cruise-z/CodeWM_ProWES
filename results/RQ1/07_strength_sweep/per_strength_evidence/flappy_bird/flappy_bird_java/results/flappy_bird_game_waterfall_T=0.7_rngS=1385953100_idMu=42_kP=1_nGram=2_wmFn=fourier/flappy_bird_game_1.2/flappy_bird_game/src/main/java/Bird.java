/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's movement and position within the game.
 */
public class Bird {
    
    /** The current y-coordinate of the bird */
    private double yPosition;
    
    /** The current velocity of the bird */
    private double velocity;
    
    /** The gravity applied to the bird */
    private static final double GRAVITY = 0.5;
    
    /** The upward force when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The width of the bird */
    private static final int WIDTH = 30;
    
    /** The height of the bird */
    private static final int HEIGHT = 30;
    
    /**
     * Constructs a new Bird object with initial position and velocity.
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
        // Apply gravity to the velocity
        this.velocity += GRAVITY;
        
        // Update the y-position based on velocity
        this.yPosition += this.velocity;
    }
    
    /**
     * Makes the bird flap upward.
     * Resets the velocity to a positive value to simulate flapping.
     */
    public void flap() {
        this.velocity = FLAP_FORCE;
    }
    
    /**
     * Gets the current y-coordinate of the bird.
     *
     * @return the y-coordinate
     */
    public double getYPosition() {
        return this.yPosition;
    }
    
    /**
     * Gets the current velocity of the bird.
     *
     * @return the velocity
     */
    public double getVelocity() {
        return this.velocity;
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