/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the state and destruction logic of bricks.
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
     * Default constructor for Brick.
     * Initializes the brick with default values.
     */
    public Brick() {
        this.x = 50;       // Default x position
        this.y = 50;       // Default y position
        this.width = 60;   // Default width
        this.height = 20;  // Default height
        this.destroyed = false;  // Initially not destroyed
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
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }

    // Getters for testing and potential future use
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }
}