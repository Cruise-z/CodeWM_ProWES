/**
 * Represents the bird in the Flappy Bird game.
 * Handles the bird's movement and position.
 */
public class Bird {
    /** Default x position of the bird */
    private static final int DEFAULT_X_POSITION = 100;
    /** Default y position of the bird */
    private static final int DEFAULT_Y_POSITION = 300;
    /** Default gravity applied to the bird */
    private static final double DEFAULT_GRAVITY = 0.5;
    /** Default lift force when bird flaps */
    private static final double DEFAULT_LIFT_FORCE = -10.0;
    
    /** Current x position of the bird */
    private int x;
    /** Current y position of the bird */
    private int y;
    /** Vertical velocity of the bird */
    private double velocity;
    /** Gravity constant */
    private final double gravity;
    /** Lift force when flapping */
    private final double liftForce;
    
    /**
     * Constructor for Bird class.
     * Initializes the bird at default position with default physics properties.
     */
    public Bird() {
        this.x = DEFAULT_X_POSITION;
        this.y = DEFAULT_Y_POSITION;
        this.velocity = 0.0;
        this.gravity = DEFAULT_GRAVITY;
        this.liftForce = DEFAULT_LIFT_FORCE;
    }
    
    /**
     * Updates the bird's position based on gravity and velocity.
     * This method should be called each frame to simulate continuous movement.
     */
    public void move() {
        // Apply gravity to velocity
        velocity += gravity;
        
        // Update y position based on velocity
        y += velocity;
    }
    
    /**
     * Makes the bird flap, applying an upward force.
     * This simulates the bird taking off or flapping its wings.
     */
    public void flap() {
        velocity = liftForce;
    }
    
    /**
     * Gets the current x position of the bird.
     *
     * @return The x coordinate of the bird
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the bird.
     *
     * @return The y coordinate of the bird
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current vertical velocity of the bird.
     *
     * @return The vertical velocity of the bird
     */
    public double getVelocity() {
        return velocity;
    }
}