/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position, dimensions, and destruction state.
 */
public class Brick {
    /** X coordinate of the brick */
    private double x;
    
    /** Y coordinate of the brick */
    private double y;
    
    /** Width of the brick */
    private int width;
    
    /** Height of the brick */
    private int height;
    
    /** Indicates whether the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to initialize the brick at the specified position and size.
     *
     * @param x X coordinate of the brick
     * @param y Y coordinate of the brick
     * @param width width of the brick
     * @param height height of the brick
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
     * After calling this method, the brick is considered destroyed.
     */
    public void destroy() {
        destroyed = true;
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
     * Get the current X coordinate of the brick.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the current Y coordinate of the brick.
     *
     * @return Y coordinate
     */
    public double getY() {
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