/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's properties and destruction logic.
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
     * Constructor for the Brick class.
     * 
     * @param x X coordinate of the brick's top-left corner.
     * @param y Y coordinate of the brick's top-left corner.
     * @param width Width of the brick.
     * @param height Height of the brick.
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
     * This method marks the brick as destroyed.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Check if the brick is destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise.
     */
    public boolean isDestroyed() {
        return destroyed;
    }
    
    /**
     * Get the x coordinate of the brick's top-left corner.
     * 
     * @return The x coordinate.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the brick's top-left corner.
     * 
     * @return The y coordinate.
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the width of the brick.
     * 
     * @return The width.
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Get the height of the brick.
     * 
     * @return The height.
     */
    public int getHeight() {
        return height;
    }
}