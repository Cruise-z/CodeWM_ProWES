/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's state and destruction logic.
 */
public class Brick {
    /** The current x-coordinate of the brick. */
    private double x;
    
    /** The current y-coordinate of the brick. */
    private double y;
    
    /** The width of the brick. */
    private double width;
    
    /** The height of the brick. */
    private double height;
    
    /** Indicates whether the brick has been destroyed. */
    private boolean destroyed;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick with default properties.
     */
    public Brick() {
        this.x = 50.0;   // Default x position
        this.y = 50.0;   // Default y position
        this.width = 60.0;   // Default width
        this.height = 20.0;   // Default height
        this.destroyed = false;   // Initially not destroyed
    }

    /**
     * Destroys the brick by marking it as destroyed.
     * This method is called when the ball collides with the brick.
     */
    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Resets the brick to its initial state.
     * This method is called at the beginning of each game session.
     */
    public void reset() {
        this.destroyed = false;
    }

    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }
}