/**
 * Represents the bird in the Flappy Bird game.
 * Handles the bird's vertical movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    /** Default gravity applied to the bird */
    private static final double DEFAULT_GRAVITY = 0.5;
    /** Default jump force applied when bird flaps */
    private static final double DEFAULT_JUMP_FORCE = -8.0;
    /** Default bird velocity */
    private static final double DEFAULT_VELOCITY = 0.0;

    /** X coordinate of the bird */
    private int x;
    /** Y coordinate of the bird */
    private int y;
    /** Vertical velocity of the bird */
    private double velocity;

    /**
     * Constructor to initialize the bird at default position.
     */
    public Bird() {
        this.x = DEFAULT_X_POSITION;
        this.y = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }

    /**
     * Constructor to initialize the bird at specified position.
     *
     * @param x initial x position
     * @param y initial y position
     */
    public Bird(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocity = DEFAULT_VELOCITY;
    }

    /**
     * Moves the bird according to its current velocity and applies gravity.
     */
    public void move() {
        // Apply gravity to the velocity
        velocity += DEFAULT_GRAVITY;
        
        // Update y position based on velocity
        y += velocity;
    }

    /**
     * Makes the bird flap upward by applying an upward force.
     */
    public void flap() {
        velocity = DEFAULT_JUMP_FORCE;
    }

    /**
     * Gets the current x position of the bird.
     *
     * @return x position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the bird.
     *
     * @return y position
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the y position of the bird.
     *
     * @param y new y position
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Gets the current velocity of the bird.
     *
     * @return velocity
     */
    public double getVelocity() {
        return velocity;
    }
}