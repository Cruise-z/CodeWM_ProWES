/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position, size, and destruction status.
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
    
    /** Indicates whether the brick has been destroyed */
    private boolean destroyed;

    /**
     * Constructor for the Brick class.
     * Initializes the brick at the specified position with given dimensions.
     *
     * @param x the X coordinate of the brick
     * @param y the Y coordinate of the brick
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
     * Destroys the brick by marking it as destroyed.
     * Once destroyed, the brick should not be rendered or interacted with.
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
     * Gets the X coordinate of the brick.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}