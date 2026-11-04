/**
 * Brick class that represents a brick in the Brick Breaker game.
 * This class handles the brick's properties and destruction logic.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private double x;
    
    /** The y-coordinate of the brick's position. */
    private double y;
    
    /** The width of the brick. */
    private static final int WIDTH = 80;
    
    /** The height of the brick. */
    private static final int HEIGHT = 30;
    
    /** Flag to indicate if the brick is destroyed. */
    private boolean destroyed;
    
    /** Default constructor for Brick class. */
    public Brick() {
        // Initialize brick at a default position
        this.x = 0;
        this.y = 0;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by setting the destroyed flag to true.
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
        return x;
    }
    
    /**
     * Gets the y-coordinate of the brick.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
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