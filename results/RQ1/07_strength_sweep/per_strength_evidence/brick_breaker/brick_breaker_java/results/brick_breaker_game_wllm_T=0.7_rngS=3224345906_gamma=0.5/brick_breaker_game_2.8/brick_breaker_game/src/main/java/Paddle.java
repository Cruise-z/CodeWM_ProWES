/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and position within the game area.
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
    private static final int PADDLE_SPEED = 5;
    
    /** Minimum x coordinate (left boundary of game area). */
    private static final int MIN_X = 0;
    
    /** Maximum x coordinate (right boundary of game area). */
    private static final int MAX_X = 800 - 100; // GAME_WIDTH - paddle width
    
    /**
     * Constructor initializes the paddle with given position and dimensions.
     *
     * @param x      Initial x coordinate of the paddle.
     * @param y      Initial y coordinate of the paddle.
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 100;
        this.height = 10;
    }
    
    /**
     * Moves the paddle left or right based on keyboard input.
     * This method updates the paddle's x position while ensuring it stays within boundaries.
     */
    public void move() {
        // In a full implementation, this would respond to input events
        // For now, we'll simulate continuous movement
        x += PADDLE_SPEED;
        
        // Keep paddle within game boundaries
        if (x < MIN_X) {
            x = MIN_X;
        } else if (x > MAX_X) {
            x = MAX_X;
        }
    }
    
    /**
     * Gets the current x coordinate of the paddle.
     *
     * @return The x coordinate.
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the paddle.
     *
     * @return The y coordinate.
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return The width.
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return The height.
     */
    public int getHeight() {
        return height;
    }
}