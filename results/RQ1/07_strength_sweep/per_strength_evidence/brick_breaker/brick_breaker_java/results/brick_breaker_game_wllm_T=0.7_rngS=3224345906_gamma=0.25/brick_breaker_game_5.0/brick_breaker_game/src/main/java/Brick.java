/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's properties and destruction logic.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private int x;
    
    /** The y-coordinate of the brick's position. */
    private int y;
    
    /** The width of the brick. */
    private int width;
    
    /** The height of the brick. */
    private int height;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick with default properties.
     */
    public Brick() {
        this.x = 50; // Default x position
        this.y = 50; // Default y position
        this.width = 60; // Default width
        this.height = 20; // Default height
        this.destroyed = false; // Initially not destroyed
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
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y-coordinate of the brick.
     *
     * @return the y-coordinate of the brick
     */
    public int getY() {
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