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

    /** Current x position of the bird */
    private int xPosition;
    /** Current y position of the bird */
    private int yPosition;
    /** Current vertical velocity of the bird */
    private int velocity;

    /**
     * Constructor for Bird class.
     * Initializes the bird at default position with zero velocity.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }

    /**
     * Updates the bird's position based on its velocity and applies gravity.
     * This method should be called each frame to animate the bird.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        velocity += GRAVITY;
        
        // Update the bird's y position based on its velocity
        yPosition += velocity;
    }

    /**
     * Makes the bird flap upward by applying an upward force.
     * This simulates the bird flapping its wings.
     */
    public void flap() {
        // Reset velocity to jump force when flapping
        velocity = JUMP_FORCE;
    }

    /**
     * Gets the current x position of the bird.
     *
     * @return The x position of the bird
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Gets the current y position of the bird.
     *
     * @return The y position of the bird
     */
    public int getYPosition() {
        return yPosition;
    }

    /**
     * Gets the current velocity of the bird.
     *
     * @return The vertical velocity of the bird
     */
    public int getVelocity() {
        return velocity;
    }
}