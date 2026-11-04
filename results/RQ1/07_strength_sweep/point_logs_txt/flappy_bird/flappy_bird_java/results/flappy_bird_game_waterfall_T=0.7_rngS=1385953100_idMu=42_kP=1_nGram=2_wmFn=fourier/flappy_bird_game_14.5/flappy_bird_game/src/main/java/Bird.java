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
    
    /** Default gravity affecting the bird */
    private static final int GRAVITY = 1;
    
    /** Default jump force applied when the bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** Current x-coordinate position of the bird */
    private int xPosition;
    
    /** Current y-coordinate position of the bird */
    private int yPosition;
    
    /** Current vertical velocity of the bird */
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
        // Apply gravity to vertical velocity
        this.verticalVelocity += GRAVITY;
        
        // Update y-position based on vertical velocity
        this.yPosition += this.verticalVelocity;
    }
    
    /**
     * Makes the bird flap upward by applying jump force
     */
    public void flap() {
        this.verticalVelocity = JUMP_FORCE;
    }
    
    /**
     * Gets the current x-coordinate position of the bird
     * 
     * @return x-coordinate position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the current y-coordinate position of the bird
     * 
     * @return y-coordinate position
     */
    public int getYPosition() {
        return this.yPosition;
    }
    
    /**
     * Gets the current vertical velocity of the bird
     * 
     * @return vertical velocity
     */
    public int getVerticalVelocity() {
        return this.verticalVelocity;
    }
}