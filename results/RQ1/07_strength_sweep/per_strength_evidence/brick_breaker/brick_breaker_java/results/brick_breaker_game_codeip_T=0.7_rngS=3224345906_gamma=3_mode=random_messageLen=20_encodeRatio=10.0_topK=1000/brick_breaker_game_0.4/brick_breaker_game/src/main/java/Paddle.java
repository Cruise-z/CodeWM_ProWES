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
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 5;
    
    /** Minimum x position of the paddle */
    private static final int MIN_X = 0;
    
    /** Maximum x position of the paddle */
    private static final int MAX_X = 800 - PADDLE_WIDTH;

    /**
     * Constructor to initialize the paddle at a given position
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally
     * @param direction direction to move ('left' or 'right')
     */
    public void move() {
        // In a real implementation, this would be called with actual input
        // For now, we'll keep it simple and just move it to the center
        this.x = Math.max(MIN_X, Math.min(MAX_X, this.x));
    }
    
    /**
     * Gets the x coordinate of the paddle
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle
     * @return width
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle
     * @return height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}