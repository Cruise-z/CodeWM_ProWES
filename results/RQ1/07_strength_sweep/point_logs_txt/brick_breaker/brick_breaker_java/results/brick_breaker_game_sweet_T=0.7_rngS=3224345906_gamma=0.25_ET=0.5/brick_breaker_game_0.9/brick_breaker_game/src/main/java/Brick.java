/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction state.
 */
public class Brick {
    /** X coordinate of the brick */
    private double x;
    
    /** Y coordinate of the brick */
    private double y;
    
    /** Width of the brick */
    private int width;
    
    /** Height of the brick */
    private int height;
    
    /** Indicates if the brick is destroyed */
    private boolean destroyed;
    
    /**
     * Constructor to initialize the brick at a given position and size.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param width width of the brick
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
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the brick is destroyed.
     *
     * @return true if destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }
    
    /**
     * Gets the x coordinate of the brick.
     *
     * @return x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the brick.
     *
     * @return y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return brick width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return brick height
     */
    public int getHeight() {
        return this.height;
    }
}