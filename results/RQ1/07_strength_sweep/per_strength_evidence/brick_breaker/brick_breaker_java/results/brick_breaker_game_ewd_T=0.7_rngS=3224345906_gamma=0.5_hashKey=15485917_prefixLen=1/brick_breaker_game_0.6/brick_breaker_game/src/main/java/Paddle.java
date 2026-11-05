/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private int width;
    
    /** Height of the paddle */
    private int height;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 10;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x      X coordinate of the paddle
     * @param y      Y coordinate of the paddle
     * @param width  Width of the paddle
     * @param height Height of the paddle
     */
    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle.
     * This method updates the paddle's position based on its speed.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll just move it horizontally for demonstration
        // Left boundary check
        if (x < 0) {
            x = 0;
        }
        // Right boundary check
        else if (x + width > 800) {
            x = 800 - width;
        }
    }
    
    /**
     * Gets the X coordinate of the paddle.
     * 
     * @return X coordinate of the paddle
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     * 
     * @return Y coordinate of the paddle
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return Width of the paddle
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return Height of the paddle
     */
    public int getHeight() {
        return height;
    }
}