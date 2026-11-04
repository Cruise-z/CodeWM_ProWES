/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private int width;
    
    /** Height of the paddle */
    private int height;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 8;
    
    /**
     * Constructor to initialize the paddle.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param width  width of the paddle
     * @param height height of the paddle
     */
    public Paddle(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle based on keyboard input.
     * In a real implementation, this would be called with input from the game loop.
     */
    public void move() {
        // This is a placeholder for paddle movement logic
        // In a full implementation, this would respond to keyboard input
        // For now, we'll just keep the paddle stationary
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
}