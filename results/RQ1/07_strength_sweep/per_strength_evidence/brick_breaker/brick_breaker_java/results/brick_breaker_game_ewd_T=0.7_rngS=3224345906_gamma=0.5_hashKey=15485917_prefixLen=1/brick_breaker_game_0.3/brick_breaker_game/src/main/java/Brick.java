/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction state.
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
    
    /** Flag indicating whether the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to initialize the brick with given parameters.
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
     * Destroy the brick by marking it as destroyed.
     * This method sets the destroyed flag to true.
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
     * Get the X coordinate of the brick.
     *
     * @return X coordinate of the brick
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the Y coordinate of the brick.
     *
     * @return Y coordinate of the brick
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the width of the brick.
     *
     * @return Width of the brick
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Get the height of the brick.
     *
     * @return Height of the brick
     */
    public double getHeight() {
        return height;
    }
}