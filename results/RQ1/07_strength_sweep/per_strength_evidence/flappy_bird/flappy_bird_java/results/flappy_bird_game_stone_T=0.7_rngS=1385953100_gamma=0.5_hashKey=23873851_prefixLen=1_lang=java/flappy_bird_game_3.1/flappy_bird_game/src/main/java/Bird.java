/**
 * Represents the bird in the Flappy Bird game.
 * Handles the bird's position, velocity, and movement logic.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 300;
    /** Default velocity of the bird */
    private static final int DEFAULT_VELOCITY = 0;
    /** Gravity applied to the bird */
    private static final int GRAVITY = 1;
    /** Jump force applied when bird flaps */
    private static final int JUMP_FORCE = -10;

    /** X position of the bird */
    private int x;
    /** Y position of the bird */
    private int y;
    /** Velocity of the bird */
    private int velocity;

    /**
     * Constructor for Bird.
     * Initializes the bird at default position with zero velocity.
     */
    public Bird() {
        this.x = DEFAULT_X_POSITION;
        this.y = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }

    /**
     * Updates the bird's position based on its velocity and gravity.
     * This method should be called each frame to animate the bird.
     */
    public void move() {
        // Apply gravity to velocity
        velocity += GRAVITY;
        
        // Update position based on velocity
        y += velocity;
    }

    /**
     * Makes the bird flap upward.
     * Resets the vertical velocity to jump force.
     */
    public void flap() {
        velocity = JUMP_FORCE;
    }

    /**
     * Gets the current x position of the bird.
     *
     * @return The x position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the bird.
     *
     * @return The y position
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current velocity of the bird.
     *
     * @return The velocity
     */
    public int getVelocity() {
        return velocity;
    }
}