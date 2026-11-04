/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the properties and behavior of individual bricks.
 */
public class Brick {
    /** X coordinate of the brick's position. */
    private double x;
    
    /** Y coordinate of the brick's position. */
    private double y;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructor for the Brick class.
     * Initializes the brick at the specified position and size.
     *
     * @param x the x-coordinate of the brick's top-left corner
     * @param y the y-coordinate of the brick's top-left corner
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
     * Gets the x-coordinate of the brick.
     *
     * @return the x-coordinate of the brick
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the brick.
     *
     * @return the y-coordinate of the brick
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public int getHeight() {
        return height;
    }
}