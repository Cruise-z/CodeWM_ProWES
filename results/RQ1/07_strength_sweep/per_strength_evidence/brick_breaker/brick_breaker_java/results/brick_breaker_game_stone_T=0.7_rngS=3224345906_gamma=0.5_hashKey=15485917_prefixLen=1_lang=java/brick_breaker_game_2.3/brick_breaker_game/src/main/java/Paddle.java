/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private double width;
    
    /** Height of the paddle. */
    private double height;
    
    /** Speed at which the paddle moves. */
    private static final double SPEED = 8.0;
    
    /**
     * Constructor initializes the paddle with given position and dimensions.
     *
     * @param x      X coordinate of the paddle's top-left corner
     * @param y      Y coordinate of the paddle's top-left corner
     * @param width  Width of the paddle
     * @param height Height of the paddle
     */
    public Paddle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle left or right based on the input.
     * This method simulates user input handling for paddle movement.
     * In a real implementation, this would be called with actual input values.
     *
     * @param direction Direction of movement: negative for left, positive for right, zero for no movement
     */
    public void move(int direction) {
        // Move left if direction is negative
        if (direction < 0) {
            x -= SPEED;
        } 
        // Move right if direction is positive
        else if (direction > 0) {
            x += SPEED;
        }
        
        // Keep the paddle within the game boundaries
        // Left boundary
        if (x < 0) {
            x = 0;
        }
        
        // Right boundary
        double maxWidth = 800 - width; // Assuming game width is 800
        if (x > maxWidth) {
            x = maxWidth;
        }
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate of the paddle
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate of the paddle
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return Width of the paddle
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public double getHeight() {
        return height;
    }
}