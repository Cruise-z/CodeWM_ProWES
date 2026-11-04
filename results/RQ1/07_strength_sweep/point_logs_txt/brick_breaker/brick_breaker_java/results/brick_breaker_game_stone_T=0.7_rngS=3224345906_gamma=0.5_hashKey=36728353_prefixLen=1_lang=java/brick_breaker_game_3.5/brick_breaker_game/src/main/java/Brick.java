/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction logic.
 */
public class Brick {
    
    /** X coordinate of the brick */
    private int x;
    
    /** Y coordinate of the brick */
    private int y;
    
    /** Width of the brick */
    private int width;
    
    /** Height of the brick */
    private int height;
    
    /** Indicates if the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to initialize the brick with given position and dimensions.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param width  width of the brick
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
     * Marks the brick as destroyed so it won't be rendered or collide anymore.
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
     * Gets the x coordinate of the brick.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Sets the x coordinate of the brick.
     *
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Gets the y coordinate of the brick.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the y coordinate of the brick.
     *
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Sets the width of the brick.
     *
     * @param width new width
     */
    public void setWidth(int width) {
        this.width = width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Sets the height of the brick.
     *
     * @param height new height
     */
    public void setHeight(int height) {
        this.height = height;
    }
}