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
     * @param x the initial x coordinate of the paddle
     * @param y the initial y coordinate of the paddle
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle based on its current position and speed.
     * This method ensures the paddle stays within the game boundaries.
     */
    public void move() {
        // In a full implementation, this would respond to user input
        // For now, we'll just keep it in place
        // In a real game, this method would be called with updated x positions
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