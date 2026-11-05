/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the brick's position, visibility, and destruction.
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
    
    /** Flag indicating whether the brick is visible (not destroyed). */
    private boolean visible;
    
    /**
     * Constructor for the Brick class.
     * Initializes the brick with specified position and default dimensions.
     *
     * @param x the x-coordinate of the brick's position
     * @param y the y-coordinate of the brick's position
     */
    public Brick(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 50;   // Default width
        this.height = 20;  // Default height
        this.visible = true; // Initially visible
    }
    
    /**
     * Destroys the brick by making it invisible.
     * This method sets the visible flag to false, indicating the brick is broken.
     */
    public void destroy() {
        this.visible = false;
    }
    
    /**
     * Checks if the brick is currently visible.
     *
     * @return true if the brick is visible, false otherwise
     */
    public boolean isVisible() {
        return this.visible;
    }
    
    /**
     * Gets the current x-coordinate of the brick.
     *
     * @return the x-coordinate of the brick
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the brick.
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