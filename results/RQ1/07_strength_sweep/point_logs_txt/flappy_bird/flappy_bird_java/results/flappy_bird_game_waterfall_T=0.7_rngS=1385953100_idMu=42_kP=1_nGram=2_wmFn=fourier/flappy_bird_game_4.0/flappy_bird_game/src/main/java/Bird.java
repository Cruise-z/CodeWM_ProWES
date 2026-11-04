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
    
    /** Default jump force applied when the bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** Current x position of the bird */
    private int xPosition;
    
    /** Current y position of the bird */
    private int yPosition;
    
    /** Current vertical velocity of the bird */
    private int velocity;
    
    /**
     * Constructor initializes the bird at its default position.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
    }
    
    /**
     * Moves the bird by updating its position based on velocity and gravity.
     * This method should be called each frame to animate the bird's movement.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        this.velocity += GRAVITY;
        
        // Update the bird's y position based on its velocity
        this.yPosition += this.velocity;
    }
    
    /**
     * Makes the bird flap upward by applying a jump force.
     * This simulates the bird flapping its wings to gain altitude.
     */
    public void flap() {
        this.velocity = JUMP_FORCE;
    }
    
    /**
     * Gets the current x position of the bird.
     *
     * @return the x position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the current y position of the bird.
     *
     * @return the y position
     */
    public int getYPosition() {
        return this.yPosition;
    }
    
    /**
     * Gets the current velocity of the bird.
     *
     * @return the velocity
     */
    public int getVelocity() {
        return this.velocity;
    }
}