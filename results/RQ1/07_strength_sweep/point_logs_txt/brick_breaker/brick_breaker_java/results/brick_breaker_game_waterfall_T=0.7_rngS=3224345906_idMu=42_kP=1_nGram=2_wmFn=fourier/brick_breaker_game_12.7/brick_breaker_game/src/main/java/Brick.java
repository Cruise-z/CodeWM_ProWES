/**
 * Brick class represents a brick object in the Brick Breaker game.
 * It handles the brick's properties and destruction logic.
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
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructor initializes the brick at the specified position with given dimensions.
     *
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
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
        return this.destroyed;
    }
    
    /**
     * Gets the X coordinate of the brick.
     *
     * @return X coordinate of the brick
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     *
     * @return Y coordinate of the brick
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return Width of the brick
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return Height of the brick
     */
    public int getHeight() {
        return this.height;
    }
}