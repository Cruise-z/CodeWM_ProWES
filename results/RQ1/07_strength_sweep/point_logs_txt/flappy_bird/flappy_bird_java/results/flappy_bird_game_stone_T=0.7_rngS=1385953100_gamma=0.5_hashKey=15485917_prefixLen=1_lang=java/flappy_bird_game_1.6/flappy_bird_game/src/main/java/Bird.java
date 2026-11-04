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
    
    /** The bird's width. */
    private static final int WIDTH = 30;
    
    /** The bird's height. */
    private static final int HEIGHT = 30;
    
    /**
     * Constructs a new Bird object at the initial position.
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
     * Makes the bird flap upward.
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
     * Sets the y-coordinate of the bird.
     *
     * @param yPosition the new y-coordinate
     */
    public void setYPosition(double yPosition) {
        this.yPosition = yPosition;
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