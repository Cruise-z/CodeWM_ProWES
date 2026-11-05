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
     * This method should be called each frame/tick to animate the bird.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        velocity += GRAVITY;
        
        // Update the bird's y-position based on its velocity
        yPosition += velocity;
    }

    /**
     * Makes the bird flap, which applies an upward force to the bird.
     * This simulates the bird flapping its wings.
     */
    public void flap() {
        velocity = JUMP_FORCE;
    }

    /**
     * Gets the current x-coordinate position of the bird.
     *
     * @return The x-coordinate position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Gets the current y-coordinate position of the bird.
     *
     * @return The y-coordinate position
     */
    public int getYPosition() {
        return yPosition;
    }

    /**
     * Gets the current vertical velocity of the bird.
     *
     * @return The vertical velocity
     */
    public int getVelocity() {
        return velocity;
    }
}