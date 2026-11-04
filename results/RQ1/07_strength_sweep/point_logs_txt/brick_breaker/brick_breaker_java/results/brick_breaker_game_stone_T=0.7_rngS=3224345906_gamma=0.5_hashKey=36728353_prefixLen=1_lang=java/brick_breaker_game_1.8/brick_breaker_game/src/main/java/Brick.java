/**
 * Brick class that represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction.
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
     * Constructor to initialize the brick at the specified position and size.
     *
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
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
        return this.destroyed;
    }
    
    /**
     * Gets the X coordinate of the brick.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     *
     * @return Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return brick width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return brick height
     */
    public int getHeight() {
        return this.height;
    }
}