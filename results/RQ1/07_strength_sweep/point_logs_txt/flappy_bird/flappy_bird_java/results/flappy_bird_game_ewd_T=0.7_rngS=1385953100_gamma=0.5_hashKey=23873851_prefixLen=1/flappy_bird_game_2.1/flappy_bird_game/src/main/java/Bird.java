/**
 * Represents the bird in the Flappy Bird game.
 * Handles the bird's movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    
    /** Default gravity applied to the bird */
    private static final double DEFAULT_GRAVITY = 0.5;
    
    /** Default jump force applied when bird flaps */
    private static final double DEFAULT_JUMP_FORCE = -8.0;
    
    /** Current x position of the bird */
    private double xPosition;
    
    /** Current y position of the bird */
    private double yPosition;
    
    /** Vertical velocity of the bird */
    private double velocity;
    
    /** Gravity constant */
    private final double gravity;
    
    /** Jump force constant */
    private final double jumpForce;

    /**
     * Constructor for Bird class.
     * Initializes the bird with default values.
     */
    public Bird() {
        this.xPosition = DEFAULT_X_POSITION;
        this.yPosition = DEFAULT_Y_POSITION;
        this.velocity = 0.0;
        this.gravity = DEFAULT_GRAVITY;
        this.jumpForce = DEFAULT_JUMP_FORCE;
    }

    /**
     * Moves the bird according to gravity and current velocity.
     */
    public void move() {
        // Apply gravity to the velocity
        velocity += gravity;
        
        // Update position based on velocity
        yPosition += velocity;
    }

    /**
     * Makes the bird flap, applying an upward force.
     */
    public void flap() {
        velocity = jumpForce;
    }

    /**
     * Gets the current x position of the bird.
     *
     * @return x position
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the current y position of the bird.
     *
     * @return y position
     */
    public double getYPosition() {
        return yPosition;
    }

    /**
     * Sets the x position of the bird.
     *
     * @param xPosition new x position
     */
    public void setXPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    /**
     * Sets the y position of the bird.
     *
     * @param yPosition new y position
     */
    public void setYPosition(double yPosition) {
        this.yPosition = yPosition;
    }

    /**
     * Gets the current velocity of the bird.
     *
     * @return velocity
     */
    public double getVelocity() {
        return velocity;
    }
}