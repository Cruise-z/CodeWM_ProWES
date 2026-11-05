/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle within the game window.
 */
public class Paddle {
    
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private int y;
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle with the specified position and dimensions.
     *
     * @param x      the x coordinate of the paddle's top-left corner
     * @param y      the y coordinate of the paddle's top-left corner
     * @param width  the width of the paddle
     * @param height the height of the paddle
     */
    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the left edge of the window.
     */
    public void moveLeft() {
        this.x -= PADDLE_SPEED;
        if (this.x < 0) {
            this.x = 0;
        }
    }
    
    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the right edge of the window.
     */
    public void moveRight() {
        this.x += PADDLE_SPEED;
        if (this.x + this.width > 800) {  // Assuming window width is 800
            this.x = 800 - this.width;
        }
    }
    
    /**
     * Moves the paddle based on keyboard input.
     * This is a placeholder method that would typically be called
     * from the game loop based on input events.
     */
    public void move() {
        // Implementation would depend on input handling system
        // For now, this method does nothing as movement is handled elsewhere
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}