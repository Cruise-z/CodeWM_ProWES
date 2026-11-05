/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction.
 */
public class Brick {
    /** X coordinate of the brick's top-left corner. */
    private int x;
    
    /** Y coordinate of the brick's top-left corner. */
    private int y;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructor for the Brick class.
     * Initializes the brick at the specified position and size.
     *
     * @param x X coordinate of the brick's top-left corner
     * @param y Y coordinate of the brick's top-left corner
     * @param width width of the brick
     * @param height height of the brick
     */
    public Brick(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick.
     * Marks the brick as destroyed so it won't be rendered or checked for collisions.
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
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     *
     * @return Y coordinate
     */
    public int getY() {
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