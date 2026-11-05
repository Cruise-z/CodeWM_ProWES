/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's properties and destruction logic.
 */
public class Brick {
    /** X coordinate of the brick's position. */
    private int x;
    
    /** Y coordinate of the brick's position. */
    private int y;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructor initializes the brick at the specified position and dimensions.
     *
     * @param x X coordinate of the brick's initial position
     * @param y Y coordinate of the brick's initial position
     * @param width Width of the brick
     * @param height Height of the brick
     */
    public Brick(int x, int y, int width, int height) {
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
        return destroyed;
    }
    
    /**
     * Gets the X coordinate of the brick.
     *
     * @return X coordinate of the brick
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     *
     * @return Y coordinate of the brick
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return Width of the brick
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return Height of the brick
     */
    public int getHeight() {
        return height;
    }
}