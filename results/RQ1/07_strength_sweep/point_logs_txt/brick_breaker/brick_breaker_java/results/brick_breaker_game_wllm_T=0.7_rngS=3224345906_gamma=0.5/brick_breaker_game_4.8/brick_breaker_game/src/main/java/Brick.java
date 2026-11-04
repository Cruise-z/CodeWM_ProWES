/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction logic.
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
     * @param x The x coordinate of the brick's top-left corner.
     * @param y The y coordinate of the brick's top-left corner.
     * @param width The width of the brick.
     * @param height The height of the brick.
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
     * This method would be called when the ball collides with the brick.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the brick is destroyed.
     *
     * @return true if the brick is destroyed, false otherwise.
     */
    public boolean isDestroyed() {
        return destroyed;
    }
    
    /**
     * Gets the x coordinate of the brick's top-left corner.
     *
     * @return The x coordinate of the brick.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the brick's top-left corner.
     *
     * @return The y coordinate of the brick.
     */
    public double getY() {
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