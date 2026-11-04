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
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the game boundaries.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - PADDLE_SPEED);
    }

    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the game boundaries.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + PADDLE_SPEED);
    }

    /**
     * Updates the paddle's position.
     * In a real implementation, this might handle input from the user.
     * For now, it just moves the paddle to the right for demonstration purposes.
     */
    public void move() {
        // For simplicity in this basic implementation,
        // we'll just move the paddle to the right
        // In a full implementation, this would respond to user input
        moveRight();
    }

    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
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