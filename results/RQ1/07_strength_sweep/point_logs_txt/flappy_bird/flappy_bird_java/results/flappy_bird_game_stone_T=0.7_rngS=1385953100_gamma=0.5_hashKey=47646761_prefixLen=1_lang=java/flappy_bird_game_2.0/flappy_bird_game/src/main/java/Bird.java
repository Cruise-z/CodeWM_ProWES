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
    
    /** Default jump force applied when the bird flaps */
    private static final int DEFAULT_JUMP_FORCE = -10;
    
    /** Current x position of the bird */
    private int xPosition;
    
    /** Current y position of the bird */
    private int yPosition;
    
    /** Vertical velocity of the bird */
    private int velocity;
    
    /** Gravity effect on the bird */
    private final int gravity;
    
    /** Jump force applied to the bird */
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
     * @param gravity Gravity effect on the bird
     * @param jumpForce Jump force applied to the bird
     */
    public Bird(int xPosition, int yPosition, int gravity, int jumpForce) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.gravity = gravity;
        this.jumpForce = jumpForce;
        this.velocity = 0;
    }
    
    /**
     * Moves the bird according to gravity and current velocity.
     * Updates the bird's position based on its velocity.
     */
    public void move() {
        velocity += gravity;
        yPosition += velocity;
    }
    
    /**
     * Makes the bird flap upward.
     * Applies an upward force to the bird.
     */
    public void flap() {
        velocity = jumpForce;
    }
    
    /**
     * Gets the current x position of the bird.
     *
     * @return x position of the bird
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the current y position of the bird.
     *
     * @return y position of the bird
     */
    public int getYPosition() {
        return yPosition;
    }
    
    /**
     * Gets the current velocity of the bird.
     *
     * @return velocity of the bird
     */
    public int getVelocity() {
        return velocity;
    }
}