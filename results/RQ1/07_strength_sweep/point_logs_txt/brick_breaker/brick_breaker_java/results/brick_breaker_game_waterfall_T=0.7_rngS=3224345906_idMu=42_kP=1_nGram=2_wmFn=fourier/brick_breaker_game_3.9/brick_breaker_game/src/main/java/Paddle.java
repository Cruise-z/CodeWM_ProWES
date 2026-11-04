/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private int x;
    
    /** Y coordinate of the paddle's position. */
    private int y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 10;
    
    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x the x coordinate of the paddle's initial position
     * @param y the y coordinate of the paddle's initial position
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on the current game state.
     * In a real implementation, this would respond to user input.
     * For this basic implementation, it moves the paddle horizontally.
     */
    public void move() {
        // Simple movement logic - moves the paddle left and right
        // In a real implementation, this would be controlled by user input
        x += PADDLE_SPEED;
        
        // Basic boundary checking to keep paddle within game area
        // Note: GAME_WIDTH is defined in Game class but we can't access it here
        // So we'll assume a reasonable width for demonstration purposes
        if (x < 0) {
            x = 0;
        } else if (x > 800 - PADDLE_WIDTH) { // Assuming game width is 800
            x = 800 - PADDLE_WIDTH;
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