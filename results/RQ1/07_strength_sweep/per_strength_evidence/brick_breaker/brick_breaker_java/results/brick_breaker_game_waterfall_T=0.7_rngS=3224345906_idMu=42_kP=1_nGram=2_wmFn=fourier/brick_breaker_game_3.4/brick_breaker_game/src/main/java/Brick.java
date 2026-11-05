/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the state and destruction of individual bricks.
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
     * @param x x coordinate of the brick
     * @param y y coordinate of the brick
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
     * Destroys the brick by marking it as destroyed.
     * In a more complex implementation, this might trigger visual effects or scoring.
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
     * Gets the x coordinate of the brick.
     *
     * @return x coordinate of the brick
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the brick.
     *
     * @return y coordinate of the brick
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return width of the brick
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return height of the brick
     */
    public int getHeight() {
        return height;
    }
}