/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** The x-coordinate of the paddle */
    private int x;
    
    /** The y-coordinate of the paddle */
    private int y;
    
    /** The width of the paddle */
    private static final int PADDLE_WIDTH = 100;
    
    /** The height of the paddle */
    private static final int PADDLE_HEIGHT = 20;
    
    /** The speed at which the paddle moves */
    private static final int PADDLE_SPEED = 10;
    
    /** Game width */
    private static final int GAME_WIDTH = 800;
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x the initial x-coordinate of the paddle
     * @param y the initial y-coordinate of the paddle
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left or right.
     * This method updates the paddle's x-coordinate based on its current position
     * and ensures it stays within the game boundaries.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll simulate movement by moving the paddle left and right
        // This is a placeholder implementation
        
        // Example movement logic (can be replaced with actual input handling)
        // Move left
        if (this.x > 0) {
            this.x -= PADDLE_SPEED;
        }
        
        // Move right
        if (this.x < GAME_WIDTH - PADDLE_WIDTH) {
            this.x += PADDLE_SPEED;
        }
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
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