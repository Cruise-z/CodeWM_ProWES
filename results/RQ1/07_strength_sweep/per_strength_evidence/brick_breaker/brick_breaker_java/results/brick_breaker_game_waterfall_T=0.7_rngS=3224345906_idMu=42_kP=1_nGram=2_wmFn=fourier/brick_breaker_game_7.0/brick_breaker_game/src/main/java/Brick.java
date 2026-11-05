/**
 * Brick class represents a brick in the Brick Breaker game that can be destroyed.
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
     * Constructor initializes the brick at the specified position with given dimensions.
     *
     * @param x X coordinate of the brick's top-left corner
     * @param y Y coordinate of the brick's top-left corner
     * @param width Width of the brick
     * @param height Height of the brick
     */
    public Brick(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by marking it as destroyed.
     * In a real implementation, this might trigger visual effects or score updates.
     */
    public void destroy() {
        this.destroyed = true;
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
     * Gets the X coordinate of the brick's top-left corner.
     *
     * @return X coordinate of the brick's top-left corner
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the brick's top-left corner.
     *
     * @return Y coordinate of the brick's top-left corner
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return Width of the brick
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return Height of the brick
     */
    public int getHeight() {
        return height;
    }
}