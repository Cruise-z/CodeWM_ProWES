/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's movement and position within the game.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 300;
    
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
     * Constructor initializes the bird with default values.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Moves the bird according to its current velocity and gravity.
     * This method updates the bird's position based on physics simulation.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        velocity += GRAVITY;
        
        // Update the bird's y position based on its velocity
        yPosition += velocity;
    }
    
    /**
     * Makes the bird flap, which increases its upward velocity.
     * This simulates the bird flapping its wings to gain altitude.
     */
    public void flap() {
        // Reset velocity to jump force when bird flaps
        velocity = JUMP_FORCE;
    }
    
    /**
     * Gets the current x position of the bird.
     * 
     * @return The x coordinate of the bird
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the current y position of the bird.
     * 
     * @return The y coordinate of the bird
     */
    public int getYPosition() {
        return yPosition;
    }
    
    /**
     * Gets the current velocity of the bird.
     * 
     * @return The vertical velocity of the bird
     */
    public int getVelocity() {
        return velocity;
    }
}