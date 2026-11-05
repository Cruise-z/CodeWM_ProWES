/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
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
        // Assuming window width is 800 based on Game class constants
        final int WINDOW_WIDTH = 800;
        this.x = Math.min(WINDOW_WIDTH - this.width, this.x + PADDLE_SPEED);
    }
    
    /**
     * Updates the paddle's position.
     * In a real implementation, this might handle input or AI movement.
     * For now, it's a placeholder that can be extended.
     */
    public void move() {
        // Placeholder for movement logic
        // In a full implementation, this would check for input keys
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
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