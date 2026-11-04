/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the visibility and destruction of bricks.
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
    
    /** Flag indicating if the brick is visible (not destroyed). */
    private boolean visible;

    /**
     * Constructor initializes the brick with default values.
     */
    public Brick() {
        this.x = 50.0;  // Default x position
        this.y = 50.0;  // Default y position
        this.width = 60.0;  // Default width
        this.height = 20.0;  // Default height
        this.visible = true;  // Initially visible
    }

    /**
     * Destroys the brick by making it invisible.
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
        return this.visible;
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
        return this.width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public double getHeight() {
        return this.height;
    }
}