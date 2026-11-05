/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position and destruction logic.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private int x;
    
    /** The y-coordinate of the brick's position. */
    private int y;
    
    /** The width of the brick. */
    private int width;
    
    /** The height of the brick. */
    private int height;
    
    /** Indicates whether the brick is visible (not destroyed). */
    private boolean visible;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick with default properties.
     */
    public Brick() {
        this.x = 0;
        this.y = 0;
        this.width = 75;
        this.height = 20;
        this.visible = true;
    }

    /**
     * Sets the position of the brick.
     *
     * @param x the new x-coordinate of the brick
     * @param y the new y-coordinate of the brick
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Destroys the brick by making it invisible.
     * This method is called when the ball hits the brick.
     */
    public void destroy() {
        this.visible = false;
    }

    /**
     * Checks if the brick is visible.
     *
     * @return true if the brick is visible, false if it's destroyed
     */
    public boolean isVisible() {
        return this.visible;
    }

    /**
     * Gets the x-coordinate of the brick.
     *
     * @return the x-coordinate of the brick
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the brick.
     *
     * @return the y-coordinate of the brick
     */
    public int getY() {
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
}