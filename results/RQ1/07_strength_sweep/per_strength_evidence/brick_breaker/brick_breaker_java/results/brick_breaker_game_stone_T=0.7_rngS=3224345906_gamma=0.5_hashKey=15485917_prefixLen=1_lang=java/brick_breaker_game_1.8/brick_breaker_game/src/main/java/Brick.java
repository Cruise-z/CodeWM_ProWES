/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position, dimensions, and destruction.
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
     * Constructor initializes the brick with given position and dimensions.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param width  width of the brick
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
     * Destroys the brick by marking it as destroyed.
     * In a more complex implementation, this might trigger visual effects or scoring.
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
     * Gets the current X coordinate of the brick.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the current Y coordinate of the brick.
     *
     * @return Y coordinate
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