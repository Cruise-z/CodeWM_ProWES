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
        // In a real implementation, this would respond to keyboard input
        // For now, we'll simulate movement by moving left and right alternately
        // This is just a placeholder for the actual movement logic
        
        // Example movement logic (to be replaced with actual input handling):
        // if (leftPressed) {
        //     x -= SPEED;
        // } else if (rightPressed) {
        //     x += SPEED;
        // }
        
        // Keep paddle within game boundaries
        // This is a simplified version - in a real game, this would depend on input
        // For demonstration purposes, we'll just keep it in place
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