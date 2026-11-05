/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's movement and position within the game.
 */
public class Bird {
    /** Default x-coordinate position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y-coordinate position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default velocity of the bird */
    private static final int DEFAULT_VELOCITY = 0;
    
    /** Default gravity applied to the bird */
    private static final int GRAVITY = 1;
    
    /** Default jump force applied when the bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** Current x-coordinate position of the bird */
    private int xPosition;
    
    /** Current y-coordinate position of the bird */
    private int yPosition;
    
    /** Current vertical velocity of the bird */
    private int velocity;

    /**
     * Constructor initializes the bird at default position.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }

    /**
     * Moves the bird by updating its position based on velocity and gravity.
     * This method should be called each frame to animate the bird's movement.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        this.velocity += GRAVITY;
        
        // Update the bird's y-position based on its velocity
        this.yPosition += this.velocity;
    }

    /**
     * Makes the bird flap upward by applying a jump force.
     * This simulates the bird flapping its wings.
     */
    public void flap() {
        this.velocity = JUMP_FORCE;
    }

    /**
     * Gets the current x-coordinate position of the bird.
     *
     * @return The x-coordinate position
     */
    public int getXPosition() {
        return this.xPosition;
    }

    /**
     * Gets the current y-coordinate position of the bird.
     *
     * @return The y-coordinate position
     */
    public int getYPosition() {
        return this.yPosition;
    }

    /**
     * Gets the current vertical velocity of the bird.
     *
     * @return The vertical velocity
     */
    public int getVelocity() {
        return this.velocity;
    }
}