/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the state and destruction of individual bricks.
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
     * Initializes the brick at the specified position and size.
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
     * Sets the destroyed flag to true.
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
     * @return x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the brick.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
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
     * Gets the height of the brick.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
}