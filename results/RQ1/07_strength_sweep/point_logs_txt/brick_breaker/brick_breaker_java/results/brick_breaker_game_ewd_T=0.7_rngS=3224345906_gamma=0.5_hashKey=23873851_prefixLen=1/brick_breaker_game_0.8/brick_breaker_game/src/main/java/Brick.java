/**
 * Brick class represents a brick that can be destroyed by the ball.
 * Each brick has a position, size, and active status.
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
    
    /** Indicates whether the brick is active (not destroyed). */
    private boolean active;

    /**
     * Constructor to initialize the brick with default values.
     */
    public Brick() {
        this.x = 50; // Default x position
        this.y = 50; // Default y position
        this.width = 60; // Default width
        this.height = 20; // Default height
        this.active = true; // By default, bricks are active
    }

    /**
     * Destroys the brick by marking it as inactive.
     */
    public void destroy() {
        this.active = false;
    }

    /**
     * Checks if the brick is active (not destroyed).
     * 
     * @return true if the brick is active, false otherwise
     */
    public boolean isActive() {
        return this.active;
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