/**
 * Brick class that represents a brick in the Brick Breaker game.
 * This class handles the state and destruction of individual bricks.
 */
public class Brick {
    /** X coordinate of the brick's top-left corner. */
    private double x;
    
    /** Y coordinate of the brick's top-left corner. */
    private double y;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructor to initialize the brick at the specified position and size.
     *
     * @param x the X coordinate of the brick's top-left corner
     * @param y the Y coordinate of the brick's top-left corner
     * @param width the width of the brick
     * @param height the height of the brick
     */
    public Brick(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /**
     * Destroy the brick.
     * This method marks the brick as destroyed and makes it invisible.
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
        return this.destroyed;
    }
    
    /**
     * Get the X coordinate of the brick.
     *
     * @return the X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Get the Y coordinate of the brick.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Get the width of the brick.
     *
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Get the height of the brick.
     *
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}