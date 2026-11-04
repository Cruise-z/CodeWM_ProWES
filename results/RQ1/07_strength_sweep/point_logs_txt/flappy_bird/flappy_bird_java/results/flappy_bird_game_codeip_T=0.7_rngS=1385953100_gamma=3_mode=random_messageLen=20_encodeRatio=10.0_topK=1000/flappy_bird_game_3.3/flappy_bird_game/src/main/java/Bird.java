/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's movement and position within the game.
 */
public class Bird {
    /** The current y-position of the bird */
    private double yPosition;
    
    /** The current y-velocity of the bird */
    private double yVelocity;
    
    /** The gravity applied to the bird */
    private static final double GRAVITY = 0.5;
    
    /** The lift force applied when the bird flaps */
    private static final double LIFT = -10.0;
    
    /** The bird's width */
    private static final int WIDTH = 30;
    
    /** The bird's height */
    private static final int HEIGHT = 30;
    
    /**
     * Constructor for Bird class.
     * Initializes the bird at the center of the screen.
     */
    public Bird() {
        this.yPosition = 250.0;
        this.yVelocity = 0.0;
    }
    
    /**
     * Updates the bird's position based on physics.
     * Applies gravity and updates the position accordingly.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        yVelocity += GRAVITY;
        
        // Update the bird's position based on its velocity
        yPosition += yVelocity;
    }
    
    /**
     * Makes the bird flap upward.
     * This reduces the bird's vertical velocity to simulate lifting.
     */
    public void flap() {
        yVelocity = LIFT;
    }
    
    /**
     * Gets the current y-position of the bird.
     *
     * @return the y-position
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