/**
 * Represents the bird entity in the Flappy Bird game.
 * Handles the bird's movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 300;
    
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
    
    /** Gravity constant */
    private final int gravity;
    
    /** Jump force constant */
    private final int jumpForce;
    
    /**
     * Constructor for Bird class.
     * Initializes the bird with default values.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = 0;
        this.gravity = DEFAULT_GRAVITY;
        this.jumpForce = DEFAULT_JUMP_FORCE;
    }
    
    /**
     * Moves the bird according to physics.
     * Applies gravity to the bird's vertical velocity and updates position.
     */
    public void move() {
        // Apply gravity to velocity
        velocity += gravity;
        
        // Update y position based on velocity
        yPosition += velocity;
    }
    
    /**
     * Makes the bird flap upward.
     * Resets the vertical velocity to the jump force.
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