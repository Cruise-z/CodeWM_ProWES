/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction state.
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
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructor for the Brick class.
     * 
     * @param x X coordinate of the brick's top-left corner
     * @param y Y coordinate of the brick's top-left corner
     * @param width width of the brick
     * @param height height of the brick
     */
    public Brick(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick.
     * After calling this method, the brick is considered destroyed.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the brick is destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }
    
    /**
     * Gets the X coordinate of the brick.
     * 
     * @return X coordinate of the brick
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     * 
     * @return Y coordinate of the brick
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     * 
     * @return width of the brick
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     * 
     * @return height of the brick
     */
    public double getHeight() {
        return height;
    }
}