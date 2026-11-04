/**
 * Represents the bird entity in the Flappy Bird game.
 * Handles the bird's movement and position within the game.
 */
public class Bird {
    /** The current y-coordinate of the bird */
    private double y;
    
    /** The vertical velocity of the bird */
    private double velocity;
    
    /** The gravitational acceleration applied to the bird */
    private static final double GRAVITY = 0.5;
    
    /** The upward force applied when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The initial y-position of the bird */
    private static final double INITIAL_Y = 250.0;
    
    /**
     * Constructs a new Bird object at the initial position.
     */
    public Bird() {
        this.y = INITIAL_Y;
        this.velocity = 0.0;
    }
    
    /**
     * Updates the bird's position based on physics.
     * Applies gravity and updates the y-coordinate.
     */
    public void move() {
        velocity += GRAVITY;
        y += velocity;
    }
    
    /**
     * Makes the bird flap upward.
     * Resets the vertical velocity to create an upward motion.
     */
    public void flap() {
        velocity = FLAP_FORCE;
    }
    
    /**
     * Gets the current y-coordinate of the bird.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Sets the y-coordinate of the bird.
     *
     * @param y the new y-coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Gets the current vertical velocity of the bird.
     *
     * @return the velocity
     */
    public double getVelocity() {
        return velocity;
    }
}