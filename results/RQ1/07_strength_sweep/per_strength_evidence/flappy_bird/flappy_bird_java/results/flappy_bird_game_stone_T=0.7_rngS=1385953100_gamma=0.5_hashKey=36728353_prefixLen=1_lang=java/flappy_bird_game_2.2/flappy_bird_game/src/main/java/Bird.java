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
    
    /** The width of the bird. */
    private static final int WIDTH = 30;
    
    /** The height of the bird. */
    private static final int HEIGHT = 30;
    
    /**
     * Constructs a new Bird object at the center of the screen.
     */
    public Bird() {
        this.yPosition = 250.0;
        this.yVelocity = 0.0;
    }
    
    /**
     * Updates the bird's position based on physics.
     * Applies gravity and updates the position.
     */
    public void move() {
        yVelocity += GRAVITY;
        yPosition += yVelocity;
    }
    
    /**
     * Makes the bird flap upwards.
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
    
    /**
     * Gets the width of the bird.
     *
     * @return The width of the bird
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bird.
     *
     * @return The height of the bird
     */
    public int getHeight() {
        return HEIGHT;
    }
}