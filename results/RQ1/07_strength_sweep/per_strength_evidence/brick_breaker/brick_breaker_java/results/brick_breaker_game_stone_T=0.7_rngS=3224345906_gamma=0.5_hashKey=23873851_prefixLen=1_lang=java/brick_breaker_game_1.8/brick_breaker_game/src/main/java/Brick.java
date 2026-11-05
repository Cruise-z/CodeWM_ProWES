/**
 * Brick class represents a brick that can be destroyed by the ball.
 * This class handles the state and destruction of individual bricks.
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
    
    /** Indicates whether the brick is currently visible/active. */
    private boolean visible;

    /**
     * Default constructor to initialize the brick with default values.
     */
    public Brick() {
        this.x = 0.0;
        this.y = 0.0;
        this.width = 80.0;
        this.height = 20.0;
        this.visible = true;
    }

    /**
     * Destroys the brick by making it invisible.
     * In a full implementation, this might trigger visual effects or scoring.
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
     * Gets the x-coordinate of the brick's position.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the brick's position.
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