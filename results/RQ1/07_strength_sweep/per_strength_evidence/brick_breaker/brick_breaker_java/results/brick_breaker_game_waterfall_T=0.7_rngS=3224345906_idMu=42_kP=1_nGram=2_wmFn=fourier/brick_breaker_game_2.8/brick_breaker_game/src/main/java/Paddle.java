/**
 * Paddle class that represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Minimum X position (left edge of the game area). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right edge of the game area minus paddle width). */
    private static final int MAX_X = 800 - PADDLE_WIDTH;
    
    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x the initial X coordinate of the paddle
     * @param y the initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on its current position.
     * In a real implementation, this would respond to user input.
     * For this basic implementation, it moves the paddle horizontally.
     */
    public void move() {
        // Simple movement logic - moves right and left periodically
        // In a real implementation, this would be controlled by input
        x += PADDLE_SPEED;
        
        // Reverse direction when hitting the edge
        if (x <= MIN_X || x >= MAX_X) {
            x = Math.max(MIN_X, Math.min(MAX_X, x));
        }
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}