/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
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
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle with the specified position and dimensions.
     *
     * @param x      the x coordinate of the paddle
     * @param y      the y coordinate of the paddle
     * @param width  the width of the paddle
     * @param height the height of the paddle
     */
    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle horizontally.
     * In a real implementation, this would respond to user input.
     * For this basic implementation, it moves the paddle to the right.
     */
    public void move() {
        // Move paddle to the right (in a real implementation, this would respond to input)
        x += PADDLE_SPEED;
        
        // Keep paddle within window bounds
        if (x < 0) {
            x = 0;
        }
        
        // Assuming window width is 800 (from Game class)
        if (x + width > 800) {
            x = 800 - width;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}