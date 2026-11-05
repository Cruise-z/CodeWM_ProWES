/**
 * Bird class represents the flappy bird in the game.
 * It handles the bird's movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default velocity of the bird */
    private static final int DEFAULT_VELOCITY = 0;
    
    /** Default gravity applied to the bird */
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
     * Constructor to initialize the bird with default values.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Move the bird according to its current velocity and apply gravity.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        velocity += GRAVITY;
        
        // Update the bird's y position based on velocity
        yPosition += velocity;
    }
    
    /**
     * Make the bird flap and change its velocity.
     */
    public void flap() {
        velocity = JUMP_FORCE;
    }
    
    /**
     * Get the current x position of the bird.
     * 
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the current y position of the bird.
     * 
     * @return the y position
     */
    public int getYPosition() {
        return yPosition;
    }
    
    /**
     * Get the current velocity of the bird.
     * 
     * @return the velocity
     */
    public int getVelocity() {
        return velocity;
    }
}