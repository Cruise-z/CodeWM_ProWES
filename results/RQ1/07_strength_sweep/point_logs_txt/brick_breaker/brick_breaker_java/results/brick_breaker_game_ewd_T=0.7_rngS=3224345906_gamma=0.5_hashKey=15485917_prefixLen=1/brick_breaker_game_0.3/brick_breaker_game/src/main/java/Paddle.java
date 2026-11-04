/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private double width;
    
    /** Height of the paddle */
    private double height;
    
    /** Speed of the paddle movement */
    private static final double PADDLE_SPEED = 8.0;
    
    /**
     * Constructor to initialize the paddle with given parameters.
     *
     * @param x      X coordinate of the paddle
     * @param y      Y coordinate of the paddle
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
     * Move the paddle left or right based on input.
     * This method updates the paddle's x position.
     */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll just keep it at the center for demonstration
        // In a full implementation, this would be controlled by keyboard input
    }
    
    /**
     * Get the X coordinate of the paddle.
     *
     * @return X coordinate of the paddle
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the Y coordinate of the paddle.
     *
     * @return Y coordinate of the paddle
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the width of the paddle.
     *
     * @return Width of the paddle
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Get the height of the paddle.
     *
     * @return Height of the paddle
     */
    public double getHeight() {
        return height;
    }
}