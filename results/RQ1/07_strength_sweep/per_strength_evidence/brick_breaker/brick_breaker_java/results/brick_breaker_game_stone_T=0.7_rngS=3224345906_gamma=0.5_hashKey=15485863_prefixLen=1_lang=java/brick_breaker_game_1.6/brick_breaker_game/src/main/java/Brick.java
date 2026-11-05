/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction status.
 */
public class Brick {
    /** The x-coordinate of the brick's top-left corner. */
    private double x;
    
    /** The y-coordinate of the brick's top-left corner. */
    private double y;
    
    /** The width of the brick. */
    private int width;
    
    /** The height of the brick. */
    private int height;
    
    /** Indicates whether the brick has been destroyed. */
    private boolean destroyed;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick with default properties.
     */
    public Brick() {
        this.x = 0;
        this.y = 0;
        this.width = 75;
        this.height = 20;
        this.destroyed = false;
    }

    /**
     * Sets the position of the brick.
     *
     * @param x the x-coordinate of the brick's top-left corner
     * @param y the y-coordinate of the brick's top-left corner
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the brick's top-left corner.
     *
     * @return the x-coordinate of the brick
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the brick's top-left corner.
     *
     * @return the y-coordinate of the brick
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }

    /**
     * Destroys the brick by marking it as destroyed.
     * This method is called when the brick is hit by the ball.
     */
    public void destroy() {
        this.destroyed = true;
    }
}