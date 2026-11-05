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
     * The paddle cannot move outside the left edge of the window.
     */
    public void moveLeft() {
        this.x = Math.max(0, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     * The paddle cannot move outside the right edge of the window.
     */
    public void moveRight() {
        // Assuming window width is 800 as defined in Game class
        final int WINDOW_WIDTH = 800;
        this.x = Math.min(WINDOW_WIDTH - this.width, this.x + PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle based on user input.
     * This is a placeholder method that could be extended to handle
     * actual input events in a real implementation.
     */
    public void move() {
        // In a real implementation, this method would respond to
        // keyboard input or other user interactions
        // For now, it does nothing as the movement is handled elsewhere
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}