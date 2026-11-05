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
     * Constructs a new Bird object with default position and velocity.
     */
    public Bird() {
        this.y = INITIAL_Y;
        this.velocity = 0.0;
    }

    /**
     * Updates the bird's position based on gravity and velocity.
     * This method should be called every frame to animate the bird.
     */
    public void move() {
        velocity += GRAVITY;
        y += velocity;
    }

    /**
     * Makes the bird flap upward by applying an upward force.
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
     * Gets the current velocity of the bird.
     *
     * @return the velocity
     */
    public double getVelocity() {
        return velocity;
    }
}