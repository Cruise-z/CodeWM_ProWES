/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction state.
 */
public class Brick {
    /** The x-coordinate of the brick */
    private double x;
    
    /** The y-coordinate of the brick */
    private double y;
    
    /** The width of the brick */
    private static final int WIDTH = 50;
    
    /** The height of the brick */
    private static final int HEIGHT = 20;
    
    /** Indicates whether the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to initialize the brick at the specified position.
     *
     * @param x the initial x-coordinate of the brick
     * @param y the initial y-coordinate of the brick
     */
    public Brick(double x, double y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by marking it as destroyed.
     * Once destroyed, the brick should not be rendered or interacted with.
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
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the brick.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}