/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's state and destruction behavior.
 */
public class Brick {
    /** Default width of the brick. */
    private static final int DEFAULT_WIDTH = 80;
    
    /** Default height of the brick. */
    private static final int DEFAULT_HEIGHT = 30;
    
    /** Default x position of the brick. */
    private static final int DEFAULT_X = 100;
    
    /** Default y position of the brick. */
    private static final int DEFAULT_Y = 100;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
    /** X coordinate of the brick's position. */
    private int x;
    
    /** Y coordinate of the brick's position. */
    private int y;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Constructs a new Brick with default properties.
     */
    public Brick() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.destroyed = false;
    }

    /**
     * Destroys the brick.
     * This method marks the brick as destroyed and would be called
     * when the ball collides with the brick.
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
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public int getHeight() {
        return height;
    }

    /**
     * Gets the x coordinate of the brick's position.
     *
     * @return the x coordinate of the brick's position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the brick's position.
     *
     * @return the y coordinate of the brick's position
     */
    public int getY() {
        return y;
    }
}