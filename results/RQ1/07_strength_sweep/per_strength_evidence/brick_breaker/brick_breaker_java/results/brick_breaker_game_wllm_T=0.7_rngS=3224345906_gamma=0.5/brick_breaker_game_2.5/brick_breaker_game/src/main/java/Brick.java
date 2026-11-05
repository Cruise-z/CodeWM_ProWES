/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction state.
 */
public class Brick {
    /** X coordinate of the brick's top-left corner. */
    private int x;
    
    /** Y coordinate of the brick's top-left corner. */
    private int y;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructs a new Brick with the specified position and dimensions.
     *
     * @param x X coordinate of the brick's top-left corner.
     * @param y Y coordinate of the brick's top-left corner.
     * @param width Width of the brick.
     * @param height Height of the brick.
     */
    public Brick(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by marking it as destroyed.
     * This method is called when the ball collides with the brick.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise.
     */
    public boolean isDestroyed() {
        return destroyed;
    }
    
    /**
     * Gets the current x-coordinate of the brick.
     *
     * @return The x-coordinate of the brick.
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the brick.
     *
     * @return The y-coordinate of the brick.
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return The width of the brick.
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return The height of the brick.
     */
    public int getHeight() {
        return height;
    }
}