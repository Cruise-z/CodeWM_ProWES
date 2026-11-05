/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the creation, drawing, and destruction of bricks.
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
     * @param x x coordinate of the brick's position
     * @param y y coordinate of the brick's position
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
     * Destroys the brick.
     * Once destroyed, the brick cannot be used again.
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
     * @return x coordinate of the brick
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the brick.
     *
     * @return y coordinate of the brick
     */
    public double getY() {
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