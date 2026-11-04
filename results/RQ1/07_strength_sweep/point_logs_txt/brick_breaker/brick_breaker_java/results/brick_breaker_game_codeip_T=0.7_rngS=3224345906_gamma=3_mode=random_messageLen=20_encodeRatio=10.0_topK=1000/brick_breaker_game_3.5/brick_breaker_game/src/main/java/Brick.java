/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's destruction logic.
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
     * Constructor to initialize the brick with default values.
     */
    public Brick() {
        this.x = 50; // Default x position
        this.y = 50; // Default y position
        this.width = 60; // Default width
        this.height = 20; // Default height
        this.destroyed = false; // Initially not destroyed
    }

    /**
     * Destroys the brick if it hasn't been destroyed already.
     */
    public void destroy() {
        if (!destroyed) {
            this.destroyed = true;
        }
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