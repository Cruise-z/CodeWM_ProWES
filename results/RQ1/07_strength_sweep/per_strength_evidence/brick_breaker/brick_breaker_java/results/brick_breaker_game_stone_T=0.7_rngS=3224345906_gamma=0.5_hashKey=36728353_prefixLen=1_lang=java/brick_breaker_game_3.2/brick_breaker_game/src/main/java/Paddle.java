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
    
    /** Minimum X position (left boundary) */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right boundary) */
    private static final int MAX_X = 800 - 100; // Assuming window width is 800 and paddle width is 100
    
    /**
     * Constructor to initialize the paddle with given position and dimensions.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 100;
        this.height = 10;
    }
    
    /**
     * Moves the paddle based on current velocity.
     * In a real implementation, this would be called repeatedly in a game loop.
     */
    public void move() {
        // For now, we're not implementing actual movement logic here
        // In a full implementation, this would update position based on input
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