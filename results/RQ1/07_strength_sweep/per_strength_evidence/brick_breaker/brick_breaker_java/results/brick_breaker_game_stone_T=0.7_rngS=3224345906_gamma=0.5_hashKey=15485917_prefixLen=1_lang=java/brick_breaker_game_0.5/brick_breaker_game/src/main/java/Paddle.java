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
    private double width;
    
    /** Height of the paddle */
    private double height;
    
    /** Speed of the paddle movement */
    private static final double PADDLE_SPEED = 8.0;
    
    /** Minimum X position (left edge of the game area) */
    private static final double MIN_X = 0;
    
    /** Maximum X position (right edge of the game area) */
    private static final double MAX_X = 800 - 100; // GAME_WIDTH - width
    
    /**
     * Constructor to initialize the paddle.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param width  width of the paddle
     * @param height height of the paddle
     */
    public Paddle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle left or right.
     * This method should be called every frame to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this would respond to input
        // For now, we'll just keep it in place
        // In a full implementation, this would be controlled by keyboard input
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
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height
     */
    public double getHeight() {
        return height;
    }
}