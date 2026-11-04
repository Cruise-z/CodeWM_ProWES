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
    private static final int WIDTH = 75;
    
    /** The height of the brick. */
    private static final int HEIGHT = 20;
    
    /** Flag indicating whether the brick has been destroyed. */
    private boolean destroyed;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick at the default position and sets it as not destroyed.
     */
    public Brick() {
        this.x = 0.0; // Default x position
        this.y = 0.0; // Default y position
        this.destroyed = false;
    }

    /**
     * Sets the position of the brick.
     *
     * @param x the new x-coordinate of the brick
     * @param y the new y-coordinate of the brick
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the brick.
     *
     * @return the x-coordinate of the brick
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the brick.
     *
     * @return the y-coordinate of the brick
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
        return WIDTH;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Marks the brick as destroyed.
     * This method sets the destroyed flag to true.
     */
    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }
}