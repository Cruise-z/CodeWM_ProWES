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
    private static final int SPEED = 10;

    /**
     * Constructs a new Paddle with the specified position and dimensions.
     *
     * @param x      X coordinate of the paddle's top-left corner
     * @param y      Y coordinate of the paddle's top-left corner
     * @param width  Width of the paddle
     * @param height Height of the paddle
     */
    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Moves the paddle horizontally. This method should be called each frame
     * to update the paddle's position based on user input.
     */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll just move it slightly to demonstrate functionality
        this.x += SPEED;
        
        // Keep the paddle within the game boundaries
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 500 - this.width) {
            this.x = 500 - this.width;
        }
    }

    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate of the paddle
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate of the paddle
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return Width of the paddle
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public int getHeight() {
        return this.height;
    }
}