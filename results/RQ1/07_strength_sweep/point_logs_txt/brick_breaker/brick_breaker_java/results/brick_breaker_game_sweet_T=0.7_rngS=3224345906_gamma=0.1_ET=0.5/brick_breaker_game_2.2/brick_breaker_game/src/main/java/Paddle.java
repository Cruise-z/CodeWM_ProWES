/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle within the game boundaries.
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
    
    /** Minimum X coordinate allowed for the paddle. */
    private static final int MIN_X = 0;
    
    /** Maximum X coordinate allowed for the paddle. */
    private static final int MAX_X = 800 - PADDLE_WIDTH;

    /**
     * Constructor to initialize the paddle at a given position.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle left.
     * Ensures the paddle doesn't move outside the game boundaries.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - PADDLE_SPEED);
    }

    /**
     * Moves the paddle right.
     * Ensures the paddle doesn't move outside the game boundaries.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + PADDLE_SPEED);
    }

    /**
     * Moves the paddle based on input direction.
     * This method can be extended to handle different input methods.
     */
    public void move() {
        // In a real implementation, this would respond to input events
        // For now, we'll keep it simple and just move left or right
        // This is where input handling would be connected in a full implementation
    }

    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return paddle width
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return paddle height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}