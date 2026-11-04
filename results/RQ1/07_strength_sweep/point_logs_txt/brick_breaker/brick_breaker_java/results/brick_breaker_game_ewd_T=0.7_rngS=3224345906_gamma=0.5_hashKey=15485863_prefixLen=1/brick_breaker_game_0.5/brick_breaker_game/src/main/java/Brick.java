/**
 * Brick class that represents a brick in the Brick Breaker game.
 * This class handles the brick's position, visibility, and destruction.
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
    
    /** The visibility status of the brick. */
    private boolean visible;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick at the default position and makes it visible.
     */
    public Brick() {
        this.x = 0.0; // Default x position
        this.y = 0.0; // Default y position
        this.visible = true; // By default, bricks are visible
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
     * Checks if the brick is currently visible.
     *
     * @return true if the brick is visible, false otherwise
     */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Destroys the brick by making it invisible.
     * This method is called when the ball collides with the brick.
     */
    public void destroy() {
        this.visible = false;
    }
}