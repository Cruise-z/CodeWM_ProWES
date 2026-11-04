/**
 * Brick class represents a brick that can be destroyed by the ball.
 * Bricks are positioned at the top of the screen and destroyed when hit by the ball.
 */
public class Brick {
    
    /** Width of the brick. */
    private final int width;
    
    /** Height of the brick. */
    private final int height;
    
    /** X coordinate of the brick's top-left corner. */
    private final int x;
    
    /** Y coordinate of the brick's top-left corner. */
    private final int y;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructs a new Brick with specified dimensions and position.
     *
     * @param width  the width of the brick
     * @param height the height of the brick
     * @param x      the x coordinate of the brick's top-left corner
     * @param y      the y coordinate of the brick's top-left corner
     */
    public Brick(int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by marking it as destroyed.
     * In a real implementation, this might also trigger visual effects.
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
    
    /**
     * Gets the x coordinate of the brick.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the brick.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
}