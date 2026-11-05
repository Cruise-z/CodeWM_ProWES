/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's position, movement, and gravity physics.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default velocity of the bird */
    private static final int DEFAULT_VELOCITY = 0;
    
    /** Gravity applied to the bird */
    private static final int GRAVITY = 1;
    
    /** Jump force applied when bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** X position of the bird */
    private int xPosition;
    
    /** Y position of the bird */
    private int yPosition;
    
    /** Velocity of the bird */
    private int velocity;
    
    /**
     * Constructor for Bird class.
     * Initializes the bird at default position.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Constructor for Bird class with custom initial position.
     *
     * @param xPosition Initial x position of the bird
     * @param yPosition Initial y position of the bird
     */
    public Bird(int xPosition, int yPosition) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Moves the bird according to its current velocity and applies gravity.
     */
    public void move() {
        // Apply gravity to velocity
        velocity += GRAVITY;
        
        // Update y position based on velocity
        yPosition += velocity;
    }
    
    /**
     * Makes the bird flap, applying an upward force.
     */
    public void flap() {
        velocity = JUMP_FORCE;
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