/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction status.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private double x;
    
    /** The y-coordinate of the brick's position. */
    private double y;
    
    /** The width of the brick. */
    private final double width;
    
    /** The height of the brick. */
    private final double height;
    
    /** Indicates whether the brick is visible (not destroyed). */
    private boolean visible;

    /**
     * Constructor to initialize the brick with default values.
     */
    public Brick() {
        this.x = 100.0; // Default x position
        this.y = 100.0; // Default y position
        this.width = 80.0; // Default width
        this.height = 30.0; // Default height
        this.visible = true; // Bricks are visible by default
    }

    /**
     * Destroys the brick by making it invisible.
     * This method should be called when the ball hits the brick.
     */
    public void destroy() {
        this.visible = false;
    }

    /**
     * Checks if the brick is visible.
     *
     * @return true if the brick is visible, false otherwise
     */
    public boolean isVisible() {
        return visible;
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
    public double getWidth() {
        return width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public double getHeight() {
        return height;
    }
}