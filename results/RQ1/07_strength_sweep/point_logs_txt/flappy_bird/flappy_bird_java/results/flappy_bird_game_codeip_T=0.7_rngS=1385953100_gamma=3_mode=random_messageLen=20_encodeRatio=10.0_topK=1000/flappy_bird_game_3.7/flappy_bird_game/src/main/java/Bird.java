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
    
    /** The upward force applied when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The initial y-position of the bird */
    private static final double INITIAL_Y_POSITION = 250.0;
    
    /**
     * Constructs a new Bird object with default position and velocity.
     */
    public Bird() {
        this.yPosition = INITIAL_Y_POSITION;
        this.yVelocity = 0.0;
    }
    
    /**
     * Moves the bird according to its current velocity and gravity.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        yVelocity += GRAVITY;
        
        // Update the bird's position based on its velocity
        yPosition += yVelocity;
    }
    
    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        yVelocity = FLAP_FORCE;
    }
    
    /**
     * Gets the current y-position of the bird.
     *
     * @return the y-position of the bird
     */
    public double getYPosition() {
        return yPosition;
    }
    
    /**
     * Sets the y-position of the bird.
     *
     * @param yPosition the new y-position of the bird
     */
    public void setYPosition(double yPosition) {
        this.yPosition = yPosition;
    }
    
    /**
     * Gets the current y-velocity of the bird.
     *
     * @return the y-velocity of the bird
     */
    public double getYVelocity() {
        return yVelocity;
    }
}