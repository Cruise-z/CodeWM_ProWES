/**
 * Bird class represents the flappy bird entity in the game.
 * It handles the bird's movement and position within the game world.
 */
public class Bird {
    
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default velocity of the bird */
    private static final int DEFAULT_VELOCITY = 0;
    
    /** Default gravity affecting the bird */
    private static final int GRAVITY = 1;
    
    /** Default jump force applied when bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** Current x position of the bird */
    private int xPosition;
    
    /** Current y position of the bird */
    private int yPosition;
    
    /** Current vertical velocity of the bird */
    private int velocity;
    
    /**
     * Constructor initializes the bird with default values.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Moves the bird according to its current velocity and gravity.
     * Updates the bird's position based on physics simulation.
     */
    public void move() {
        // Apply gravity to velocity
        this.velocity += GRAVITY;
        
        // Update position based on velocity
        this.yPosition += this.velocity;
    }
    
    /**
     * Makes the bird flap, applying an upward force to its velocity.
     */
    public void flap() {
        this.velocity = JUMP_FORCE;
    }
    
    /**
     * Gets the current x position of the bird.
     *
     * @return x position of the bird
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the current y position of the bird.
     *
     * @return y position of the bird
     */
    public int getYPosition() {
        return this.yPosition;
    }
    
    /**
     * Gets the current velocity of the bird.
     *
     * @return velocity of the bird
     */
    public int getVelocity() {
        return this.velocity;
    }
}