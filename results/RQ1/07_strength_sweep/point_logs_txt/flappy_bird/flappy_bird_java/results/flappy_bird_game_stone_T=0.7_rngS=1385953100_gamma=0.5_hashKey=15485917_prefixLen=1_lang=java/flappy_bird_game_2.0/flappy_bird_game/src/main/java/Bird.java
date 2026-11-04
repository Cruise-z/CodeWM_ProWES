/**
 * Represents the bird entity in the Flappy Bird game.
 * This class handles the bird's movement and position within the game.
 */
public class Bird {
    /** The current y-coordinate of the bird */
    private double yPosition;
    
    /** The current velocity of the bird (used for gravity and flapping) */
    private double velocity;
    
    /** The gravity applied to the bird */
    private static final double GRAVITY = 0.5;
    
    /** The upward force applied when the bird flaps */
    private static final double FLAP_FORCE = -8.0;
    
    /** The bird's width for collision detection */
    private static final int WIDTH = 30;
    
    /** The bird's height for collision detection */
    private static final int HEIGHT = 30;

    /**
     * Constructs a new Bird object at the initial position.
     */
    public Bird() {
        this.yPosition = 250.0;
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
     * This simulates the bird taking off or flapping its wings.
     */
    public void flap() {
        velocity = FLAP_FORCE;
    }

    /**
     * Gets the current y-coordinate of the bird.
     *
     * @return the y-position of the bird
     */
    public double getYPosition() {
        return yPosition;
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
     * Gets the width of the bird for collision detection.
     *
     * @return the width of the bird
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bird for collision detection.
     *
     * @return the height of the bird
     */
    public int getHeight() {
        return HEIGHT;
    }
}