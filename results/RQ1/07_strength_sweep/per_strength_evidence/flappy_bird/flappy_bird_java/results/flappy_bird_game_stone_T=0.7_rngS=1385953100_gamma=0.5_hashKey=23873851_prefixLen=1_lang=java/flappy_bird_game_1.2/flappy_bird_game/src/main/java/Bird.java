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
    private int xPosition;
    /** Current y position of the bird */
    private int yPosition;
    /** Vertical velocity of the bird */
    private double verticalVelocity;
    /** Gravity constant */
    private final double gravity;
    /** Lift force when flapping */
    private final double liftForce;

    /**
     * Constructor for Bird class.
     * Initializes the bird with default values.
     */
    public Bird() {
        this(DEFAULT_X_POSITION, DEFAULT_Y_POSITION, DEFAULT_GRAVITY, DEFAULT_LIFT_FORCE);
    }

    /**
     * Constructor for Bird class with custom parameters.
     *
     * @param xPosition initial x position
     * @param yPosition initial y position
     * @param gravity gravity constant
     * @param liftForce lift force when flapping
     */
    public Bird(int xPosition, int yPosition, double gravity, double liftForce) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.verticalVelocity = 0.0;
        this.gravity = gravity;
        this.liftForce = liftForce;
    }

    /**
     * Moves the bird according to physics.
     * Applies gravity and updates position.
     */
    public void move() {
        // Apply gravity to vertical velocity
        verticalVelocity += gravity;
        
        // Update y position based on vertical velocity
        yPosition += (int) verticalVelocity;
    }

    /**
     * Makes the bird flap.
     * Resets vertical velocity to lift force.
     */
    public void flap() {
        verticalVelocity = liftForce;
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
     * Gets the vertical velocity of the bird.
     *
     * @return vertical velocity
     */
    public double getVerticalVelocity() {
        return verticalVelocity;
    }
}