/**
 * Brick class represents a brick in the Brick Breaker game.
 * Bricks can be destroyed when hit by the ball.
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
        this.x = 50.0;   // Default x position
        this.y = 50.0;   // Default y position
        this.width = 60.0;   // Default width
        this.height = 20.0;   // Default height
        this.destroyed = false;   // Initially not destroyed
    }

    /**
     * Destroys the brick.
     * Marks the brick as destroyed so it won't be rendered or collide anymore.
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