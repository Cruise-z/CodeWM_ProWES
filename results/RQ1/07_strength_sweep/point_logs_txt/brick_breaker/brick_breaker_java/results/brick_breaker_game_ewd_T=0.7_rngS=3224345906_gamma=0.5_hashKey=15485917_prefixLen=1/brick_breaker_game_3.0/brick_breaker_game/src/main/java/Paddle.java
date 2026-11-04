/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private int y;
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 10;
    
    /** Minimum X position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right boundary). */
    private static final int MAX_X = 800 - 100; // GAME_WIDTH - width
    
    /**
     * Constructor initializes the paddle with given position and dimensions.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param width  width of the paddle
     * @param height height of the paddle
     */
    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle left or right based on user input.
     * This method ensures the paddle stays within the game boundaries.
     */
    public void move() {
        // In a real implementation, this would respond to input events
        // For simplicity, we'll simulate continuous movement
        x += PADDLE_SPEED;
        
        // Keep paddle within bounds
        if (x < MIN_X) {
            x = MIN_X;
        } else if (x > MAX_X) {
            x = MAX_X;
        }
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate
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
    
    /**
     * Checks if the paddle intersects with another object.
     * This is a simplified intersection check.
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Ball) {
            Ball ball = (Ball) other;
            return ball.getX() < x + width &&
                   ball.getX() + ball.getSize() > x &&
                   ball.getY() < y + height &&
                   ball.getY() + ball.getSize() > y;
        }
        return false;
    }
}