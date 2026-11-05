/**
 * Bird class represents the flappy bird entity in the game.
 * This class handles the bird's movement and position.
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
        this(DEFAULT_X_POSITION, DEFAULT_Y_POSITION, DEFAULT_GRAVITY, DEFAULT_JUMP_FORCE);
    }
    
    /**
     * Constructor for Bird class with custom parameters.
     * 
     * @param xPosition Initial x position of the bird
     * @param yPosition Initial y position of the bird
     * @param gravity Gravity constant
     * @param jumpForce Jump force when bird flaps
     */
    public Bird(int xPosition, int yPosition, int gravity, int jumpForce) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.velocity = 0;
        this.gravity = gravity;
        this.jumpForce = jumpForce;
    }
    
    /**
     * Move the bird according to physics.
     * Applies gravity to the bird's velocity and updates its position.
     */
    public void move() {
        // Apply gravity to velocity
        velocity += gravity;
        
        // Update position based on velocity
        yPosition += velocity;
    }
    
    /**
     * Make the bird flap upward.
     * Resets the velocity to the jump force to simulate a flap.
     */
    public void flap() {
        velocity = jumpForce;
    }
    
    /**
     * Get the current x position of the bird.
     * 
     * @return x position of the bird
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the current y position of the bird.
     * 
     * @return y position of the bird
     */
    public int getYPosition() {
        return yPosition;
    }
    
    /**
     * Get the current velocity of the bird.
     * 
     * @return velocity of the bird
     */
    public int getVelocity() {
        return velocity;
    }
}