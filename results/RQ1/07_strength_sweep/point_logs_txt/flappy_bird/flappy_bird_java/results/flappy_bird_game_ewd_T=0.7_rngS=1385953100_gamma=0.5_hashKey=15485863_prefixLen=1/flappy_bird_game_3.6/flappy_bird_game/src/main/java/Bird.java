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
     * Constructs a new Bird with default values.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
        this.gravity = DEFAULT_GRAVITY;
        this.jumpForce = DEFAULT_JUMP_FORCE;
    }
    
    /**
     * Constructs a new Bird with specified initial position.
     *
     * @param xPosition initial x position
     * @param yPosition initial y position
     */
    public Bird(int xPosition, int yPosition) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.velocity = DEFAULT_VELOCITY;
        this.gravity = DEFAULT_GRAVITY;
        this.jumpForce = DEFAULT_JUMP_FORCE;
    }
    
    /**
     * Updates the bird's position based on physics.
     * Applies gravity to the bird's velocity and updates position.
     */
    public void move() {
        velocity += gravity;
        yPosition += velocity;
    }
    
    /**
     * Makes the bird flap upward.
     * Resets the vertical velocity to the jump force.
     */
    public void flap() {
        velocity = jumpForce;
    }
    
    /**
     * Gets the current x position of the bird.
     *
     * @return x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the current y position of the bird.
     *
     * @return y position
     */
    public int getYPosition() {
        return yPosition;
    }
    
    /**
     * Sets the x position of the bird.
     *
     * @param xPosition new x position
     */
    public void setXPosition(int xPosition) {
        this.xPosition = xPosition;
    }
    
    /**
     * Sets the y position of the bird.
     *
     * @param yPosition new y position
     */
    public void setYPosition(int yPosition) {
        this.yPosition = yPosition;
    }
}