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
     * In a real implementation, this would be called from the game loop
     * and would respond to user input.
     */
    public void move() {
        // In a real implementation, this would check for input
        // For now, we'll just move it to the right for demonstration
        this.x += PADDLE_SPEED;
        
        // Simple boundary checking to keep paddle within screen
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 800 - this.width) {
            this.x = 800 - this.width;
        }
    }
    
    /**
     * Gets the X coordinate of the paddle.
     * 
     * @return X coordinate of the paddle
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     * 
     * @return Y coordinate of the paddle
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return Width of the paddle
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return Height of the paddle
     */
    public int getHeight() {
        return this.height;
    }
}