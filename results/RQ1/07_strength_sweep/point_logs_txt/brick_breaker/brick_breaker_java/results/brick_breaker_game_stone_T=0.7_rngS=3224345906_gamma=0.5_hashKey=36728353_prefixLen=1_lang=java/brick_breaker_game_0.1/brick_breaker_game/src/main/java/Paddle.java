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
    private static final double PADDLE_SPEED = 5.0;
    
    /**
     * Constructs a new Paddle with specified position and dimensions.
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
     * Moves the paddle.
     * This method would typically be called in the game loop to update the paddle's position.
     * For this implementation, it just returns as the actual movement logic is handled elsewhere.
     */
    public void move() {
        // In a real implementation, this would handle keyboard input or AI movement
        // For now, we just return as the movement is handled by the Game class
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
    
    /**
     * Sets the X coordinate of the paddle.
     *
     * @param x New X coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
}