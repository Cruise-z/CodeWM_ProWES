/**
 * Represents the bird entity in the Flappy Bird game.
 * Handles the bird's vertical movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default gravity applied to the bird */
    private static final int DEFAULT_GRAVITY = 1;
    
    /** Default jump force applied when bird flaps */
    private static final int DEFAULT_JUMP_FORCE = -10;
    
    /** Current x position of the bird */
    private int xPosition;
    
    /** Current y position of the bird */
    private int yPosition;
    
    /** Vertical velocity of the bird */
    private int velocity;
    
    /** Gravity effect on the bird */
    private int gravity;
    
    /** Jump force when bird flaps */
    private int jumpForce;

    /**
     * Constructor initializes the bird with default values.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = 0;
        this.gravity = DEFAULT_GRAVITY;
        this.jumpForce = DEFAULT_JUMP_FORCE;
    }

    /**
     * Updates the bird's position based on gravity and velocity.
     * This method should be called each frame to simulate continuous motion.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        velocity += gravity;
        
        // Update the bird's y position based on its velocity
        yPosition += velocity;
    }

    /**
     * Makes the bird flap upward by applying a jump force.
     * This simulates the bird taking off or flapping its wings.
     */
    public void flap() {
        velocity = jumpForce;
    }

    /**
     * Gets the current x position of the bird.
     *
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Gets the current y position of the bird.
     *
     * @return the y position
     */
    public int getYPosition() {
        return yPosition;
    }

    /**
     * Gets the current vertical velocity of the bird.
     *
     * @return the velocity
     */
    public int getVelocity() {
        return velocity;
    }
}