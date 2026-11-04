/**
 * Brick class that represents a brick in the Brick Breaker game.
 * This class handles the destruction of bricks when hit by the ball.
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
     * Default constructor that initializes the brick with default values.
     */
    public Brick() {
        this.x = 50.0;   // Default x position
        this.y = 50.0;   // Default y position
        this.width = 60.0;  // Default width
        this.height = 20.0;  // Default height
        this.destroyed = false;  // Initially not destroyed
    }
    
    /**
     * Destroys the brick.
     * This method marks the brick as destroyed.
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
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the brick.
     *
     * @return the y-coordinate of the brick
     */
    public double getY() {
        return this.y;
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