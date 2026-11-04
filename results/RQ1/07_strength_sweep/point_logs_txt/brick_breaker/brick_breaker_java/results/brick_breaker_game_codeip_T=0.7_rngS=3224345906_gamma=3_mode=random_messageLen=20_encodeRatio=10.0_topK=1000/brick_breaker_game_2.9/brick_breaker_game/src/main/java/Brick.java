/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's state and destruction logic.
 */
public class Brick {
    /** The x-coordinate of the brick */
    private int x;
    
    /** The y-coordinate of the brick */
    private int y;
    
    /** The width of the brick */
    private int width;
    
    /** The height of the brick */
    private int height;
    
    /** Indicates whether the brick is destroyed */
    private boolean destroyed;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick with default properties.
     */
    public Brick() {
        this.x = 0;
        this.y = 0;
        this.width = 80;
        this.height = 30;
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
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }

    /**
     * Gets the x-coordinate of the brick.
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the brick.
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the brick.
     * @return the width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the brick.
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}