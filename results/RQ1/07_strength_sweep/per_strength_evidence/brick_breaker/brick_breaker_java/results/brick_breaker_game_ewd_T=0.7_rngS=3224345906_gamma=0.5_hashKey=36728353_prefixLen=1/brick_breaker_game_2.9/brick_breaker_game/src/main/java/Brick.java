/**
 * Brick class represents a brick in the Brick Breaker game.
 * Bricks can be destroyed when hit by the ball.
 */
public class Brick {
    
    /** X coordinate of the brick's top-left corner. */
    private double x;
    
    /** Y coordinate of the brick's top-left corner. */
    private double y;
    
    /** Width of the brick. */
    private final double width;
    
    /** Height of the brick. */
    private final double height;
    
    /** Flag indicating whether the brick has been destroyed. */
    private boolean destroyed;
    
    /**
     * Constructs a new Brick with the specified position and dimensions.
     *
     * @param x      the x coordinate of the brick's top-left corner
     * @param y      the y coordinate of the brick's top-left corner
     * @param width  the width of the brick
     * @param height the height of the brick
     */
    public Brick(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /**
     * Marks the brick as destroyed.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Resets the brick to its original position and state.
     *
     * @param x the new x coordinate of the brick's top-left corner
     * @param y the new y coordinate of the brick's top-left corner
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }
    
    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }
    
    /**
     * Gets the x coordinate of the brick's top-left corner.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the brick's top-left corner.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return the width
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public double getHeight() {
        return height;
    }
}