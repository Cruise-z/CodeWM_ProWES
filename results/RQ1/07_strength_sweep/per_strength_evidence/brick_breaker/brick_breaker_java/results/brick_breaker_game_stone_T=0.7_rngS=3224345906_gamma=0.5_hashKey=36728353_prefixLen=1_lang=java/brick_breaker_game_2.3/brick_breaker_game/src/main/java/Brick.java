/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction.
 */
public class Brick {
    
    /** Width of the brick. */
    private final int width;
    
    /** Height of the brick. */
    private final int height;
    
    /** X coordinate of the brick's top-left corner. */
    private final double x;
    
    /** Y coordinate of the brick's top-left corner. */
    private final double y;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructs a new Brick with specified dimensions and position.
     *
     * @param width  the width of the brick
     * @param height the height of the brick
     * @param x      the x coordinate of the brick's top-left corner
     * @param y      the y coordinate of the brick's top-left corner
     */
    public Brick(int width, int height, double x, double y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by marking it as destroyed.
     * This method is called when the ball collides with the brick.
     */
    public void destroy() {
        destroyed = true;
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
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}