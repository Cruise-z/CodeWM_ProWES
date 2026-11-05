/**
 * Brick class represents a brick that can be destroyed by the ball.
 * Bricks are positioned at the top of the screen and are destroyed when hit by the ball.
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
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Constructs a new Brick with the specified dimensions and position.
     *
     * @param width width of the brick
     * @param height height of the brick
     * @param x x coordinate of the brick's top-left corner
     * @param y y coordinate of the brick's top-left corner
     */
    public Brick(int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick.
     * After calling this method, the brick is considered destroyed.
     */
    public void destroy() {
        destroyed = true;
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