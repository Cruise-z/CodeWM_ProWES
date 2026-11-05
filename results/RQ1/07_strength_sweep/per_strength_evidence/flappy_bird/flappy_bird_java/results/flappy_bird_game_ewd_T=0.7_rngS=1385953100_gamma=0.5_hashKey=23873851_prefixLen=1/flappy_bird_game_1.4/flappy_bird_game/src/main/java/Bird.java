/**
 * Bird class represents the flappy bird in the game.
 * It handles the bird's vertical movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 250;
    /** Default gravity applied to the bird */
    private static final double DEFAULT_GRAVITY = 0.5;
    /** Default upward thrust when bird flaps */
    private static final double DEFAULT_FLAP_FORCE = -8.0;
    
    /** Current x position of the bird */
    private int xPosition;
    /** Current y position of the bird */
    private int yPosition;
    /** Vertical velocity of the bird */
    private double velocity;
    /** Gravity constant */
    private final double gravity;
    /** Flap force constant */
    private final double flapForce;
    
    /**
     * Constructor to initialize the bird with default values.
     */
    public Bird() {
        this(DEFAULT_X_POSITION, DEFAULT_Y_POSITION, DEFAULT_GRAVITY, DEFAULT_FLAP_FORCE);
    }
    
    /**
     * Constructor to initialize the bird with custom values.
     *
     * @param xPosition Initial x position
     * @param yPosition Initial y position
     * @param gravity Gravity constant
     * @param flapForce Flap force constant
     */
    public Bird(int xPosition, int yPosition, double gravity, double flapForce) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.velocity = 0.0;
        this.gravity = gravity;
        this.flapForce = flapForce;
    }
    
    /**
     * Move the bird according to physics.
     * Applies gravity to the bird's velocity and updates its position.
     */
    public void move() {
        // Apply gravity to velocity
        velocity += gravity;
        
        // Update y position based on velocity
        yPosition += velocity;
    }
    
    /**
     * Make the bird flap upward.
     * Resets the vertical velocity to the flap force.
     */
    public void flap() {
        velocity = flapForce;
    }
    
    /**
     * Get the current x position of the bird.
     *
     * @return x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the current y position of the bird.
     *
     * @return y position
     */
    public int getYPosition() {
        return yPosition;
    }
    
    /**
     * Get the current velocity of the bird.
     *
     * @return velocity
     */
    public double getVelocity() {
        return velocity;
    }
}