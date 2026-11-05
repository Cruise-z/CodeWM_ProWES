/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's movement and position.
 */
public class Bird {
    /** The y-coordinate of the bird's position */
    private double yPosition;
    
    /** The vertical velocity of the bird */
    private double velocity;
    
    /** The gravity applied to the bird */
    private static final double GRAVITY = 0.5;
    
    /** The upward force when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The initial y-position of the bird */
    private static final double INITIAL_Y_POSITION = 250.0;
    
    /**
     * Constructor for Bird class.
     * Initializes the bird's position and velocity.
     */
    public Bird() {
        this.yPosition = INITIAL_Y_POSITION;
        this.velocity = 0.0;
    }
    
    /**
     * Moves the bird according to physics.
     * Applies gravity and updates the bird's position.
     */
    public void move() {
        // Apply gravity to the velocity
        velocity += GRAVITY;
        
        // Update the bird's position based on velocity
        yPosition += velocity;
    }
    
    /**
     * Makes the bird flap upward.
     * Resets the velocity to a positive value to simulate flapping.
     */
    public void flap() {
        velocity = FLAP_FORCE;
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
     * Gets the current velocity of the bird.
     *
     * @return the velocity of the bird
     */
    public double getVelocity() {
        return velocity;
    }
}