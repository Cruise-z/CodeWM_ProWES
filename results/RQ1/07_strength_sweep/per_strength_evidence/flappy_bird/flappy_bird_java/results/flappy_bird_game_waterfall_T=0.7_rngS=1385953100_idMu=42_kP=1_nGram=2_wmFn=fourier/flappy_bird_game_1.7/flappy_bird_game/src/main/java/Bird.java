/**
 * Bird class represents the flappy bird entity in the game.
 * It handles the bird's movement and position within the game world.
 */
public class Bird {
    
    /** The current y-coordinate of the bird */
    private double yPosition;
    
    /** The current velocity of the bird (used for gravity and flapping) */
    private double velocity;
    
    /** The acceleration due to gravity */
    private static final double GRAVITY = 0.5;
    
    /** The upward force applied when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The bird's width for collision detection */
    private static final double WIDTH = 30.0;
    
    /** The bird's height for collision detection */
    private static final double HEIGHT = 30.0;
    
    /**
     * Constructs a new Bird object with default starting position and velocity.
     */
    public Bird() {
        this.yPosition = 250.0; // Starting Y position
        this.velocity = 0.0;   // Initial velocity
    }
    
    /**
     * Updates the bird's position based on its velocity and applies gravity.
     * This method should be called every frame to animate the bird.
     */
    public void move() {
        // Apply gravity to the velocity
        this.velocity += GRAVITY;
        
        // Update position based on velocity
        this.yPosition += this.velocity;
    }
    
    /**
     * Makes the bird flap upward by applying an upward force.
     * This simulates the bird flapping its wings.
     */
    public void flap() {
        this.velocity = FLAP_FORCE;
    }
    
    /**
     * Gets the current Y position of the bird.
     *
     * @return the y-coordinate of the bird's center
     */
    public double getYPosition() {
        return this.yPosition;
    }
    
    /**
     * Gets the current velocity of the bird.
     *
     * @return the vertical velocity of the bird
     */
    public double getVelocity() {
        return this.velocity;
    }
    
    /**
     * Gets the width of the bird for collision detection.
     *
     * @return the width of the bird
     */
    public double getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bird for collision detection.
     *
     * @return the height of the bird
     */
    public double getHeight() {
        return HEIGHT;
    }
}