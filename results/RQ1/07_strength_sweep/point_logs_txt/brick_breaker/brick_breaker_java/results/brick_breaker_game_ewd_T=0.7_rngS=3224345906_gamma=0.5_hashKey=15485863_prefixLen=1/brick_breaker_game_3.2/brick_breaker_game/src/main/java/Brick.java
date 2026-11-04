/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the state and destruction behavior of individual bricks.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private double xPosition;
    
    /** The y-coordinate of the brick's position. */
    private double yPosition;
    
    /** The width of the brick. */
    private double width;
    
    /** The height of the brick. */
    private double height;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick with default values.
     */
    public Brick() {
        this.xPosition = 0.0;
        this.yPosition = 0.0;
        this.width = 80.0;
        this.height = 20.0;
        this.destroyed = false;
    }

    /**
     * Destroys the brick.
     * Sets the destroyed flag to true, indicating the brick is no longer active.
     */
    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Checks if the brick is destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }

    /**
     * Gets the current x-coordinate of the brick.
     *
     * @return the x-coordinate of the brick
     */
    public double getXPosition() {
        return this.xPosition;
    }

    /**
     * Gets the current y-coordinate of the brick.
     *
     * @return the y-coordinate of the brick
     */
    public double getYPosition() {
        return this.yPosition;
    }

    /**
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public double getHeight() {
        return this.height;
    }
}