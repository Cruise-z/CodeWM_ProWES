/**
 * Brick class that represents a brick in the Brick Breaker game.
 * This class handles the brick's state and destruction logic.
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
    private boolean isDestroyed;
    
    /** Default constructor for the Brick class. */
    public Brick() {
        this.x = 0.0;
        this.y = 0.0;
        this.width = 80.0;
        this.height = 20.0;
        this.isDestroyed = false;
    }
    
    /**
     * Destroys the brick by setting its destroyed flag to true.
     * This method represents the brick being hit and destroyed.
     */
    public void destroy() {
        this.isDestroyed = true;
    }
    
    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return isDestroyed;
    }
}