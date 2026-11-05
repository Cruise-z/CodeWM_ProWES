/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's properties and destruction logic.
 */
public class Brick {
    /** X coordinate of the brick's top-left corner. */
    private int x;
    
    /** Y coordinate of the brick's top-left corner. */
    private int y;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Constructs a new Brick with the specified position and dimensions.
     *
     * @param x      X coordinate of the brick's top-left corner
     * @param y      Y coordinate of the brick's top-left corner
     * @param width  Width of the brick
     * @param height Height of the brick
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
     * This method should be called when the brick is hit by the ball.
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
     * Gets the X coordinate of the brick.
     *
     * @return X coordinate of the brick
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the Y coordinate of the brick.
     *
     * @return Y coordinate of the brick
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return Width of the brick
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return Height of the brick
     */
    public int getHeight() {
        return this.height;
    }
}