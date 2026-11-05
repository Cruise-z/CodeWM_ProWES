/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction.
 */
public class Brick {
    /** X coordinate of the brick */
    private double x;
    
    /** Y coordinate of the brick */
    private double y;
    
    /** Width of the brick */
    private double width;
    
    /** Height of the brick */
    private double height;
    
    /** Flag indicating if the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to initialize the brick.
     *
     * @param x      X coordinate of the brick
     * @param y      Y coordinate of the brick
     * @param width  Width of the brick
     * @param height Height of the brick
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
     * Marks the brick as destroyed so it won't be rendered or processed further.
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
     * @return X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     *
     * @return Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return width
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return height
     */
    public double getHeight() {
        return height;
    }
}