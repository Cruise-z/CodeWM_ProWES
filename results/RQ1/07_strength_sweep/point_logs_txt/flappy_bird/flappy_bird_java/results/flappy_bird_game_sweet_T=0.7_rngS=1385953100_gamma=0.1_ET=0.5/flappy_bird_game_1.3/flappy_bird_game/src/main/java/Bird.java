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
    private static final int DEFAULT_GRAVITY = 1;
    /** Default lift force when the bird flaps */
    private static final int DEFAULT_LIFT_FORCE = -10;
    
    /** Current x position of the bird */
    private int xPosition;
    /** Current y position of the bird */
    private int yPosition;
    /** Vertical velocity of the bird */
    private int velocity;
    /** Gravity affecting the bird */
    private final int gravity;
    /** Lift force when flapping */
    private final int liftForce;
    
    /**
     * Constructs a new Bird with default properties.
     */
    public Bird() {
        this(DEFAULT_X_POSITION, DEFAULT_Y_POSITION, DEFAULT_GRAVITY, DEFAULT_LIFT_FORCE);
    }
    
    /**
     * Constructs a new Bird with specified properties.
     *
     * @param xPosition initial x position
     * @param yPosition initial y position
     * @param gravity gravity value
     * @param liftForce lift force when flapping
     */
    public Bird(int xPosition, int yPosition, int gravity, int liftForce) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.velocity = 0;
        this.gravity = gravity;
        this.liftForce = liftForce;
    }
    
    /**
     * Moves the bird according to physics.
     * Applies gravity and updates position.
     */
    public void move() {
        velocity += gravity;
        yPosition += velocity;
    }
    
    /**
     * Makes the bird flap, applying lift force.
     */
    public void flap() {
        velocity = liftForce;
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