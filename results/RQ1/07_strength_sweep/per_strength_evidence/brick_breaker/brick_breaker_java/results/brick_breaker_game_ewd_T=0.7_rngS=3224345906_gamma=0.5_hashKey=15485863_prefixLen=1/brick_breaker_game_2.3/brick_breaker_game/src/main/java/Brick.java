/**
 * Brick class that represents a brick in the Brick Breaker game.
 * This class handles the state and destruction of individual bricks.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private double x;
    
    /** The y-coordinate of the brick's position. */
    private double y;
    
    /** The width of the brick. */
    private double width;
    
    /** The height of the brick. */
    private double height;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Constructs a new Brick with default properties.
     */
    public Brick() {
        this.x = 0.0;
        this.y = 0.0;
        this.width = 75.0;
        this.height = 20.0;
        this.destroyed = false;
    }

    /**
     * Destroys the brick by marking it as destroyed.
     * In a real implementation, this would handle visual removal or other cleanup.
     */
    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }

    /**
     * Gets the x-coordinate of the brick's position.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the brick's position.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return the width
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public double getHeight() {
        return this.height;
    }
}