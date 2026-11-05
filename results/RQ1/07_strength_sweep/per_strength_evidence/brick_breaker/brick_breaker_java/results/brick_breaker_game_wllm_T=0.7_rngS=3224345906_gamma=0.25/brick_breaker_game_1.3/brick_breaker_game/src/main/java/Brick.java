/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction.
 */
public class Brick {
    /** The x-coordinate of the brick */
    private int x;
    
    /** The y-coordinate of the brick */
    private int y;
    
    /** The width of the brick */
    private static final int BRICK_WIDTH = 80;
    
    /** The height of the brick */
    private static final int BRICK_HEIGHT = 30;
    
    /** Indicates whether the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor for the Brick class.
     * Initializes the brick at the specified position.
     *
     * @param x the initial x-coordinate of the brick
     * @param y the initial y-coordinate of the brick
     */
    public Brick(int x, int y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick.
     * Marks the brick as destroyed so it can be removed from the game.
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
        return BRICK_WIDTH;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public int getHeight() {
        return BRICK_HEIGHT;
    }
}