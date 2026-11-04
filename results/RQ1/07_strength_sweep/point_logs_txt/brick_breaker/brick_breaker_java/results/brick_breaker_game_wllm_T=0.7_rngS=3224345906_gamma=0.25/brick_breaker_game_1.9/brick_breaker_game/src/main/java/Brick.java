/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position, size, and destruction state.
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
    
    /** Flag indicating whether the brick has been destroyed. */
    private boolean destroyed;

    /**
     * Constructor for the Brick class.
     * Initializes the brick at the specified position with given dimensions.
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
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }

    /**
     * Gets the current x coordinate of the brick.
     *
     * @return x coordinate of the brick
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the brick.
     *
     * @return y coordinate of the brick
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return width of the brick
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return height of the brick
     */
    public int getHeight() {
        return this.height;
    }
}