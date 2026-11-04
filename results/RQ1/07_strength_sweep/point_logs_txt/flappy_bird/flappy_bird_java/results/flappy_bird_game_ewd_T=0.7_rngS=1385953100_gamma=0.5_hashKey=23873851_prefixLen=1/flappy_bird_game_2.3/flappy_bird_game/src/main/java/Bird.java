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
    private double x;
    /** Current y position of the bird */
    private double y;
    /** Vertical velocity of the bird */
    private double velocity;
    /** Gravity constant affecting the bird */
    private final double gravity;
    /** Lift force when the bird flaps */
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
     * Constructor for Bird class with custom parameters.
     *
     * @param x initial x position
     * @param y initial y position
     * @param gravity gravity constant
     * @param liftForce lift force when flapping
     */
    public Bird(double x, double y, double gravity, double liftForce) {
        this.x = x;
        this.y = y;
        this.velocity = 0.0;
        this.gravity = gravity;
        this.liftForce = liftForce;
    }
    
    /**
     * Moves the bird according to gravity and current velocity.
     * Updates the bird's position based on its velocity.
     */
    public void move() {
        velocity += gravity;
        y += velocity;
    }
    
    /**
     * Makes the bird flap upward.
     * Applies an upward force to the bird, changing its velocity.
     */
    public void flap() {
        velocity = liftForce;
    }
    
    /**
     * Gets the current x position of the bird.
     *
     * @return x position
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the bird.
     *
     * @return y position
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the current velocity of the bird.
     *
     * @return vertical velocity
     */
    public double getVelocity() {
        return velocity;
    }
}