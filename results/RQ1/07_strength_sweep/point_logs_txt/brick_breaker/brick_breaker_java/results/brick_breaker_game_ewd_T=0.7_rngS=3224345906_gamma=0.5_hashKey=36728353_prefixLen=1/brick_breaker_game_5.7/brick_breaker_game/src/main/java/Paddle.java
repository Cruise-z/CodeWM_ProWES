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
     * Moves the paddle left or right based on keyboard input.
     * This method updates the paddle's x position.
     */
    public void move() {
        // In a full implementation, this would respond to keyboard input
        // For now, we'll simulate movement by moving the paddle left and right
        // in a simple pattern for demonstration purposes
        
        // Move left
        x -= PADDLE_SPEED;
        
        // If paddle goes off the left side, wrap around to the right
        if (x < 0) {
            x = 0;
        }
        
        // Move right
        x += PADDLE_SPEED;
        
        // If paddle goes off the right side, wrap around to the left
        if (x > 800 - width) {  // Assuming window width is 800
            x = 800 - width;
        }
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