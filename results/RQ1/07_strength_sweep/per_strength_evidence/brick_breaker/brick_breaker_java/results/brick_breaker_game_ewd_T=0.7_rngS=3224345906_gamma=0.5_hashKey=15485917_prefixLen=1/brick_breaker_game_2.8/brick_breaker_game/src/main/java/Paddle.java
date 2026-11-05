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
     * Moves the paddle left or right based on user input.
     * This method should be called in the game loop to update paddle position.
     */
    public void move() {
        // In a real implementation, this would respond to input events
        // For now, we'll simulate movement by updating position
        // This is a placeholder for environment-dependent logic
        this.x += SPEED;
        
        // Keep paddle within screen boundaries
        if (this.x < 0) {
            this.x = 0;
        }
        // Assuming screen width is 800 based on Game class constants
        if (this.x > 800 - this.width) {
            this.x = 800 - this.width;
        }
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate of the paddle
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate of the paddle
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return Width of the paddle
     */
    public double getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public double getHeight() {
        return this.height;
    }
}