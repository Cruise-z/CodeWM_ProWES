/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the state and behavior of individual bricks.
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
     * Constructor initializes the brick with default properties.
     */
    public Brick() {
        this.x = 0;
        this.y = 0;
        this.width = 75;
        this.height = 20;
        this.destroyed = false;
    }

    /**
     * Constructor initializes the brick with specified position and size.
     *
     * @param x the x-coordinate of the brick's position
     * @param y the y-coordinate of the brick's position
     * @param width the width of the brick
     * @param height the height of the brick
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
     * Gets the x-coordinate of the brick.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the brick.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}