/**
 * Bird class represents the flappy bird entity in the game.
 * It handles the bird's movement and position within the game world.
 */
public class Bird {
    
    /** Default x-coordinate position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y-coordinate position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default vertical velocity of the bird */
    private static final int DEFAULT_VERTICAL_VELOCITY = 0;
    
    /** Gravity applied to the bird */
    private static final int GRAVITY = 1;
    
    /** Jump force applied when the bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** X-coordinate position of the bird */
    private int xPosition;
    
    /** Y-coordinate position of the bird */
    private int yPosition;
    
    /** Vertical velocity of the bird */
    private int verticalVelocity;
    
    /**
     * Constructor initializes the bird at default position
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.verticalVelocity = DEFAULT_VERTICAL_VELOCITY;
    }
    
    /**
     * Moves the bird by updating its position based on velocity
     */
    public void move() {
        // Apply gravity to the bird's vertical velocity
        this.verticalVelocity += GRAVITY;
        
        // Update the bird's y-position based on vertical velocity
        this.yPosition += this.verticalVelocity;
    }
    
    /**
     * Makes the bird flap upward
     */
    public void flap() {
        this.verticalVelocity = JUMP_FORCE;
    }
    
    /**
     * Gets the current x-position of the bird
     *
     * @return x-position of the bird
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the current y-position of the bird
     *
     * @return y-position of the bird
     */
    public int getYPosition() {
        return this.yPosition;
    }
    
    /**
     * Gets the current vertical velocity of the bird
     *
     * @return vertical velocity of the bird
     */
    public int getVerticalVelocity() {
        return this.verticalVelocity;
    }
}