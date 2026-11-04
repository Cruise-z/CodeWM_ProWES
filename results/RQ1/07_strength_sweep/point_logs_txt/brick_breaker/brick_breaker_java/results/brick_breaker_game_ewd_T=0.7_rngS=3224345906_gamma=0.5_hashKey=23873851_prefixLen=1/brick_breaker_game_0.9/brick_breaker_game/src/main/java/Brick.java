/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's state and destruction behavior.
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
     * Default constructor for the Brick class.
     * Initializes the brick with default values.
     */
    public Brick() {
        this.x = 50.0;   // Default x position
        this.y = 50.0;   // Default y position
        this.width = 60.0;  // Default width
        this.height = 20.0;  // Default height
        this.destroyed = false;  // Initially not destroyed
    }

    /**
     * Destroys the brick.
     * This method marks the brick as destroyed.
     */
    public void destroy() {
        if (!destroyed) {
            destroyed = true;
            System.out.println("Brick destroyed at (" + this.x + ", " + this.y + ")");
        }
    }

    /**
     * Checks if the brick is destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }

    /**
     * Gets the x-coordinate of the brick's position.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the brick's position.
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