/**
 * Brick class that represents a brick in the Brick Breaker game.
 * This class handles the brick's destruction logic.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private double x;
    
    /** The y-coordinate of the brick's position. */
    private double y;
    
    /** The width of the brick. */
    private static final double WIDTH = 75.0;
    
    /** The height of the brick. */
    private static final double HEIGHT = 20.0;
    
    /** Flag to indicate if the brick is destroyed. */
    private boolean isDestroyed;
    
    /** Default constructor for Brick class. */
    public Brick() {
        // Initialize brick at a default position
        this.x = 0.0;
        this.y = 0.0;
        this.isDestroyed = false;
    }
    
    /**
     * Destroys the brick.
     * 
     * @return true if the brick was successfully destroyed, false if already destroyed
     */
    public boolean destroy() {
        if (!isDestroyed) {
            isDestroyed = true;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the brick is destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return isDestroyed;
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
    public double getWidth() {
        return this.WIDTH;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public double getHeight() {
        return this.HEIGHT;
    }
}