/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction.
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
    
    /** Flag indicating if the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to initialize the brick with given parameters.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param width  width of the brick
     * @param height height of the brick
     */
    public Brick(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /**
     * Destroy the brick.
     * Marks the brick as destroyed so it won't be rendered or processed further.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Check if the brick is destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }
    
    /**
     * Get the x coordinate of the brick.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the brick.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Get the width of the brick.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Get the height of the brick.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
}