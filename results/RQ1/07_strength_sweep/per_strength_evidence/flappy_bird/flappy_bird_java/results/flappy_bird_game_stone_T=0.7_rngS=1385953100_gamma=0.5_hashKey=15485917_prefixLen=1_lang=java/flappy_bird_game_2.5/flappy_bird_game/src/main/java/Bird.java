/**
 * Represents the bird entity in the Flappy Bird game.
 * This class handles the bird's movement and position within the game.
 */
public class Bird {
    /** The current y-coordinate of the bird */
    private double yPosition;
    
    /** The current velocity of the bird (used for gravity and flapping) */
    private double velocity;
    
    /** The gravity applied to the bird each frame */
    private static final double GRAVITY = 0.5;
    
    /** The upward force applied when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The initial y-position of the bird */
    private static final double INITIAL_Y_POSITION = 250.0;

    /**
     * Constructs a new Bird object with default starting position.
     */
    public Bird() {
        this.yPosition = INITIAL_Y_POSITION;
        this.velocity = 0.0;
    }

    /**
     * Updates the bird's position based on gravity and velocity.
     * This method should be called each frame to simulate continuous movement.
     */
    public void move() {
        velocity += GRAVITY;
        yPosition += velocity;
    }

    /**
     * Makes the bird flap upward by applying an upward force.
     * This simulates the bird taking off or changing direction.
     */
    public void flap() {
        velocity = FLAP_FORCE;
    }

    /**
     * Gets the current y-coordinate of the bird.
     *
     * @return the y-coordinate of the bird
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
     * Gets the current velocity of the bird.
     *
     * @return the velocity of the bird
     */
    public double getVelocity() {
        return velocity;
    }

    /**
     * Sets the velocity of the bird.
     *
     * @param velocity the new velocity
     */
    public void setVelocity(double velocity) {
        this.velocity = velocity;
    }
}