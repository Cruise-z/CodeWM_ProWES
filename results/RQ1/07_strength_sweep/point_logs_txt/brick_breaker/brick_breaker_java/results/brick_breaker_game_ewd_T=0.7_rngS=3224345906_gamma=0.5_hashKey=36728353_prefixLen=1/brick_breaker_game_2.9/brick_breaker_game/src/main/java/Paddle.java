/**
 * Paddle class represents the paddle that the player controls in the Brick Breaker game.
 * The paddle moves horizontally at the bottom of the screen in response to user input.
 */
public class Paddle {
    
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private final double width;
    
    /** Height of the paddle. */
    private final double height;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /**
     * Constructs a new Paddle with the specified position and dimensions.
     *
     * @param x      the x coordinate of the paddle's top-left corner
     * @param y      the y coordinate of the paddle's top-left corner
     * @param width  the width of the paddle
     * @param height the height of the paddle
     */
    public Paddle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle to the left.
     * The paddle cannot move beyond the left edge of the window.
     */
    public void moveLeft() {
        this.x = Math.max(0, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     * The paddle cannot move beyond the right edge of the window.
     */
    public void moveRight() {
        // Assuming window width is 800 as defined in Game class
        final int WINDOW_WIDTH = 800;
        this.x = Math.min(WINDOW_WIDTH - this.width, this.x + PADDLE_SPEED);
    }
    
    /**
     * Updates the paddle's position.
     * In a real game this method would respond to input events,
     * but for now it just provides a placeholder for future implementation.
     */
    public void move() {
        // Placeholder for input handling
        // In a full implementation, this would check for keyboard input
    }
    
    /**
     * Gets the x coordinate of the paddle's top-left corner.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle's top-left corner.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public double getHeight() {
        return height;
    }
}