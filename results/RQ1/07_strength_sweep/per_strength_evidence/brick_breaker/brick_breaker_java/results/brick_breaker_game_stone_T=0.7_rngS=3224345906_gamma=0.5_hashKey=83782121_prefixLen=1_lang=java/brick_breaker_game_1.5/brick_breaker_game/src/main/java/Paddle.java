/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private int y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 10;
    
    /** Minimum X coordinate (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum X coordinate (right boundary). */
    private static final int MAX_X = 800 - PADDLE_WIDTH;

    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x the initial X coordinate
     * @param y the initial Y coordinate
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle horizontally.
     * The paddle can only move within the game boundaries.
     */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll simulate movement by moving left and right
        // This is a placeholder for input handling
        
        // Example movement logic (to be replaced with actual input handling):
        // if (leftKeyPressed) {
        //     x = Math.max(MIN_X, x - PADDLE_SPEED);
        // } else if (rightKeyPressed) {
        //     x = Math.min(MAX_X, x + PADDLE_SPEED);
        // }
    }

    /**
     * Gets the X coordinate of the paddle.
     *
     * @return the X coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return the Y coordinate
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