/**
 * Paddle class represents the paddle that the player controls.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private int y;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle with specified dimensions and position.
     *
     * @param width  the width of the paddle
     * @param height the height of the paddle
     * @param x      the x coordinate of the paddle's top-left corner
     * @param y      the y coordinate of the paddle's top-left corner
     */
    public Paddle(int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left or right based on input.
     * This method updates the paddle's x position.
     */
    public void move() {
        // In a real implementation, this would respond to keyboard input
        // For now, we'll just move it left and right in a simple pattern
        // This is just a placeholder implementation
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the x coordinate of the paddle's top-left corner.
     *
     * @return the x coordinate of the paddle's top-left corner
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle's top-left corner.
     *
     * @return the y coordinate of the paddle's top-left corner
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the x coordinate of the paddle's top-left corner.
     *
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
}