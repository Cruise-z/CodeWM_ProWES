/**
 * Bird class represents the bird entity in the Flappy Bird game.
 * It handles the bird's movement and position within the game.
 */
public class Bird {
    /** Default x-coordinate position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y-coordinate position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default velocity of the bird */
    private static final int DEFAULT_VELOCITY = 0;
    
    /** Default gravity applied to the bird */
    private static final int DEFAULT_GRAVITY = 1;
    
    /** Default jump force applied when bird flaps */
    private static final int DEFAULT_JUMP_FORCE = -10;
    
    /** Current x-coordinate position of the bird */
    private int xPosition;
    
    /** Current y-coordinate position of the bird */
    private int yPosition;
    
    /** Current vertical velocity of the bird */
    private int velocity;
    
    /** Gravity constant affecting the bird's fall */
    private int gravity;
    
    /** Jump force applied when the bird flaps */
    private int jumpForce;

    /**
     * Constructor initializes the bird with default values.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = DEFAULT_VELOCITY;
        this.gravity = DEFAULT_GRAVITY;
        this.jumpForce = DEFAULT_JUMP_FORCE;
    }

    /**
     * Move the bird according to its current velocity and gravity.
     * This method updates the bird's position based on physics.
     */
    public void move() {
        // Apply gravity to the bird's velocity
        velocity += gravity;
        
        // Update the bird's y-position based on its velocity
        yPosition += velocity;
    }

    /**
     * Make the bird flap, which applies an upward force.
     * This simulates the bird taking off or flapping its wings.
     */
    public void flap() {
        velocity = jumpForce;
    }

    /**
     * Get the current x-coordinate position of the bird.
     *
     * @return x-coordinate position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Get the current y-coordinate position of the bird.
     *
     * @return y-coordinate position
     */
    public int getYPosition() {
        return yPosition;
    }

    /**
     * Get the current vertical velocity of the bird.
     *
     * @return vertical velocity
     */
    public int getVelocity() {
        return velocity;
    }

    /**
     * Set the x-coordinate position of the bird.
     *
     * @param xPosition new x-coordinate position
     */
    public void setXPosition(int xPosition) {
        this.xPosition = xPosition;
    }

    /**
     * Set the y-coordinate position of the bird.
     *
     * @param yPosition new y-coordinate position
     */
    public void setYPosition(int yPosition) {
        this.yPosition = yPosition;
    }

    /**
     * Set the vertical velocity of the bird.
     *
     * @param velocity new vertical velocity
     */
    public void setVelocity(int velocity) {
        this.velocity = velocity;
    }
}