/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private int width;
    
    /** Height of the paddle */
    private int height;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 5;

    /**
     * Constructor to initialize the paddle.
     *
     * @param x      X coordinate of the paddle
     * @param y      Y coordinate of the paddle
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
     * Moves the paddle left or right.
     * This method updates the paddle's x-coordinate based on the direction.
     *
     * @param direction Direction to move ('left' or 'right')
     */
    public void move() {
        // In a real implementation, this would handle keyboard input
        // For now, we'll just move it to the right for demonstration
        this.x += PADDLE_SPEED;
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
     * @return Width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return Height
     */
    public int getHeight() {
        return height;
    }
}