/**
 * Represents the bird in the Flappy Bird game.
 * Handles the bird's movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default velocity of the bird */
    private static final int DEFAULT_VELOCITY = 0;
    
    /** Default gravity applied to the bird */
    private static final int DEFAULT_GRAVITY = 1;
    
    /** Default jump force applied when bird flaps */
    private static final int DEFAULT_JUMP_FORCE = -10;
    
    /** Current x position of the bird */
    private int xPosition;
    
    /** Current y position of the bird */
    private int yPosition;
    
    /** Current vertical velocity of the bird */
    private int velocity;
    
    /** Gravity constant affecting the bird */
    private int gravity;
    
    /** Jump force applied when bird flaps */
    private int jumpForce;
    
    /**
     * Constructor to initialize the bird with default values.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
        this.gravity = DEFAULT_GRAVITY;
        this.jumpForce = DEFAULT_JUMP_FORCE;
    }
    
    /**
     * Move the bird according to its physics.
     * Applies gravity to the bird's velocity and updates its position.
     */
    public void move() {
        velocity += gravity;
        yPosition += velocity;
    }
    
    /**
     * Make the bird flap and change its velocity.
     * This simulates the bird taking off or flapping its wings.
     */
    public void flap() {
        velocity = jumpForce;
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
     * Set the y position of the bird.
     * 
     * @param yPosition the new y position
     */
    public void setYPosition(int yPosition) {
        this.yPosition = yPosition;
    }
}