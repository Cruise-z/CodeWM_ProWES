/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the state of the brick and its destruction logic.
 */
public class Brick {
    /** The x-coordinate of the brick's top-left corner. */
    private int x;
    
    /** The y-coordinate of the brick's top-left corner. */
    private int y;
    
    /** The width of the brick. */
    private int width;
    
    /** The height of the brick. */
    private int height;
    
    /** Flag indicating whether the brick has been destroyed. */
    private boolean destroyed;
    
    /**
     * Constructor for the Brick class.
     *
     * @param x      the x-coordinate of the brick's top-left corner
     * @param y      the y-coordinate of the brick's top-left corner
     * @param width  the width of the brick
     * @param height the height of the brick
     */
    public Brick(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick.
     * Sets the destroyed flag to true.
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
     * Gets the x-coordinate of the brick.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the brick.
     *
     * @return the y-coordinate
     */
    public int getY() {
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