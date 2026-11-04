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
     * Constructs a new Brick at the specified position and size.
     *
     * @param x The X coordinate of the brick.
     * @param y The Y coordinate of the brick.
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
     * Once destroyed, the brick should not be rendered or interacted with.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise.
     */
    public boolean isDestroyed() {
        return destroyed;
    }
    
    /**
     * Gets the current X coordinate of the brick.
     *
     * @return The X coordinate of the brick.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the brick.
     *
     * @return The Y coordinate of the brick.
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