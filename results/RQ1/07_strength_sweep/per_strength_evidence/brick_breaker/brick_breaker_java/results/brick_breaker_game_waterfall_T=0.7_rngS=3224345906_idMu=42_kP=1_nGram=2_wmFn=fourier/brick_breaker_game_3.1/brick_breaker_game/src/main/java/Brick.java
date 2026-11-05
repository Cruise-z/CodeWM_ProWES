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
    private double width;
    
    /** The height of the brick. */
    private double height;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;
    
    /** Default constructor for the Brick class. */
    public Brick() {
        this.x = 0.0;
        this.y = 0.0;
        this.width = 80.0;
        this.height = 20.0;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by setting its destroyed flag to true.
     * In a real implementation, this might also handle visual effects or scoring.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }
}