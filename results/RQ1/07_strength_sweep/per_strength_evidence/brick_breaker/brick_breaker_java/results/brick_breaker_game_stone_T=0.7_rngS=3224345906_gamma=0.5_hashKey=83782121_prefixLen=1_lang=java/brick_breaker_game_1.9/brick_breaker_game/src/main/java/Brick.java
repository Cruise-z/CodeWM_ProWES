/**
 * Brick class represents a brick in the Brick Breaker game.
 * Bricks can be destroyed by the ball and disappear from the game.
 */
public class Brick {
    /** X coordinate of the brick's top-left corner. */
    private double x;
    
    /** Y coordinate of the brick's top-left corner. */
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
     * @param x the x coordinate of the brick's top-left corner
     * @param y the y coordinate of the brick's top-left corner
     * @param width the width of the brick
     * @param height the height of the brick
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
     * After calling this method, the brick is considered destroyed and should not be rendered.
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
     * Gets the x coordinate of the brick.
     *
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the brick.
     *
     * @return the y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}