/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position, size, and destruction state.
 */
public class Brick {
    /** The current x-coordinate of the brick's left edge. */
    private double x;
    
    /** The current y-coordinate of the brick's top edge. */
    private double y;
    
    /** The width of the brick in pixels. */
    private final double width;
    
    /** The height of the brick in pixels. */
    private final double height;
    
    /** Indicates whether the brick has been destroyed. */
    private boolean destroyed;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick with default dimensions and position.
     */
    public Brick() {
        this.width = 75.0;
        this.height = 20.0;
        this.x = 50.0;  // Default x position
        this.y = 50.0;  // Default y position
        this.destroyed = false;
    }

    /**
     * Constructor for the Brick class with specified position.
     * 
     * @param x the x-coordinate of the brick's left edge
     * @param y the y-coordinate of the brick's top edge
     */
    public Brick(double x, double y) {
        this();
        this.x = x;
        this.y = y;
    }

    /**
     * Destroys the brick by marking it as destroyed.
     * Once destroyed, the brick should not participate in collision detection.
     */
    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Updates the brick's state.
     * In a more complex implementation, this could handle brick animations or effects.
     */
    public void update() {
        // In a more complex implementation, this would handle brick animations or effects
        // For now, we just ensure the brick is properly updated
    }

    /**
     * Resets the brick to its initial state.
     * This is typically called at the start of a new game or level.
     */
    public void reset() {
        this.destroyed = false;
        // Note: x and y positions remain unchanged for reset
    }

    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }

    /**
     * Gets the current x-coordinate of the brick's left edge.
     *
     * @return the x-coordinate of the brick's left edge
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the brick's top edge.
     *
     * @return the y-coordinate of the brick's top edge
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public double getWidth() {
        return width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public double getHeight() {
        return height;
    }
}