/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction logic.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private double x;
    
    /** The y-coordinate of the brick's position. */
    private double y;
    
    /** The width of the brick. */
    private final int width = 75;
    
    /** The height of the brick. */
    private final int height = 20;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick with default position and sets it as not destroyed.
     */
    public Brick() {
        this.x = 0;
        this.y = 0;
        this.destroyed = false;
    }

    /**
     * Sets the position of the brick.
     *
     * @param x the x-coordinate of the brick's position
     * @param y the y-coordinate of the brick's position
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the brick's position.
     *
     * @return the x-coordinate of the brick's position
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the brick's position.
     *
     * @return the y-coordinate of the brick's position
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public int getHeight() {
        return height;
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
     * Destroys the brick.
     * This method marks the brick as destroyed, making it invisible and uncollidable.
     */
    public void destroy() {
        this.destroyed = true;
    }
}