/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position, size, and destruction state.
 */
public class Brick {
    /** X coordinate of the brick */
    private int x;
    
    /** Y coordinate of the brick */
    private int y;
    
    /** Width of the brick */
    private int width;
    
    /** Height of the brick */
    private int height;
    
    /** Flag indicating whether the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to create a brick with specified position and dimensions.
     * @param x X coordinate of the brick
     * @param y Y coordinate of the brick
     * @param width Width of the brick
     * @param height Height of the brick
     */
    public Brick(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by setting the destroyed flag to true.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the brick is destroyed.
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }
    
    /**
     * Gets the x coordinate of the brick.
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the brick.
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     * @return height
     */
    public int getHeight() {
        return height;
    }
}