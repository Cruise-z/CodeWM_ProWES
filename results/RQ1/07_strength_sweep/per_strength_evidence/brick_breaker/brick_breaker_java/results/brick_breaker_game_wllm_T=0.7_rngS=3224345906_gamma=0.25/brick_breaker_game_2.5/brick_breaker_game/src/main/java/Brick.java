/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the destruction of bricks when hit by the ball.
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
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Constructs a new Brick with default properties.
     */
    public Brick() {
        this.x = 50.0;   // Default x position
        this.y = 50.0;   // Default y position
        this.width = 60.0;   // Default width
        this.height = 20.0;   // Default height
        this.destroyed = false;   // Initially not destroyed
    }

    /**
     * Destroys the brick.
     * This method marks the brick as destroyed.
     * In a full implementation, this might also trigger visual effects or scoring.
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
}