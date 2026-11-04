/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the state and behavior of individual bricks.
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
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Constructor initializes the brick at the specified position and size.
     *
     * @param x the initial x-coordinate of the brick
     * @param y the initial y-coordinate of the brick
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
     * This method marks the brick as destroyed.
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
     * Gets the current x-coordinate of the brick.
     *
     * @return the x-coordinate of the brick
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the current y-coordinate of the brick.
     *
     * @return the y-coordinate of the brick
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public int getHeight() {
        return this.height;
    }
}