/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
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
    private int speed;
    
    /** Left boundary of the game window */
    private static final int LEFT_BOUNDARY = 0;
    
    /** Right boundary of the game window */
    private static final int RIGHT_BOUNDARY = 800; // Assuming WINDOW_WIDTH = 800
    
    /**
     * Constructor for the Paddle class.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param width  width of the paddle
     * @param height height of the paddle
     * @param speed  speed of the paddle movement
     */
    public Paddle(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
    }
    
    /**
     * Moves the paddle.
     * This method would typically be called in the game loop
     * to update the paddle's position based on user input.
     * For this implementation, it moves the paddle to the right.
     */
    public void move() {
        // Move the paddle to the right (this is a simplified implementation)
        // In a full implementation, this would respond to keyboard input
        this.x += speed;
        
        // Keep the paddle within the game boundaries
        if (this.x < LEFT_BOUNDARY) {
            this.x = LEFT_BOUNDARY;
        }
        
        if (this.x + this.width > RIGHT_BOUNDARY) {
            this.x = RIGHT_BOUNDARY - this.width;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate
     */
    public int getY() {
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