/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction state.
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
     * Constructor for the Brick class.
     * 
     * @param x X coordinate of the brick's position.
     * @param y Y coordinate of the brick's position.
     * @param width Width of the brick.
     * @param height Height of the brick.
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
     * After calling this method, the brick is considered destroyed.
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
        return this.destroyed;
    }
    
    /**
     * Gets the current x coordinate of the brick.
     * 
     * @return The x coordinate of the brick.
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the brick.
     * 
     * @return The y coordinate of the brick.
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the brick.
     * 
     * @return The width of the brick.
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the brick.
     * 
     * @return The height of the brick.
     */
    public int getHeight() {
        return this.height;
    }
}