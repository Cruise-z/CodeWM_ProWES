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
    private static final int WIDTH = 30;
    
    /** The bird's height for collision detection */
    private static final int HEIGHT = 30;
    
    /**
     * Constructor initializes the bird at the starting position
     */
    public Bird() {
        this.yPosition = 250.0;
        this.velocity = 0.0;
    }
    
    /**
     * Updates the bird's position based on physics (gravity)
     * This method should be called each frame to animate the bird
     */
    public void move() {
        // Apply gravity to the bird's velocity
        this.velocity += GRAVITY;
        
        // Update the bird's position based on its velocity
        this.yPosition += this.velocity;
    }
    
    /**
     * Makes the bird flap upward
     * This simulates the bird flapping its wings
     */
    public void flap() {
        this.velocity = FLAP_FORCE;
    }
    
    /**
     * Gets the current y-coordinate of the bird
     *
     * @return the y-position of the bird
     */
    public double getYPosition() {
        return this.yPosition;
    }
    
    /**
     * Gets the current velocity of the bird
     *
     * @return the velocity of the bird
     */
    public double getVelocity() {
        return this.velocity;
    }
    
    /**
     * Gets the width of the bird for collision detection
     *
     * @return the width of the bird
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bird for collision detection
     *
     * @return the height of the bird
     */
    public int getHeight() {
        return HEIGHT;
    }
}