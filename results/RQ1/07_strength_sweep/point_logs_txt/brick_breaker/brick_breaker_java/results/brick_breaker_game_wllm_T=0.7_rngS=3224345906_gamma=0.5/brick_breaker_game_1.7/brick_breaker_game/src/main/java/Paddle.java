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
    private static final int PADDLE_HEIGHT = 10;
    
    /** Speed of the paddle movement. */
    private static final int PADDLE_SPEED = 10;
    
    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x X coordinate of the paddle's initial position
     * @param y Y coordinate of the paddle's initial position
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally.
     * This method updates the paddle's x-coordinate based on its current position
     * and the defined speed.
     */
    public void move() {
        // In a full implementation, this would respond to user input
        // For now, we'll simulate movement by moving left and right
        // This is a placeholder for input handling
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return The X coordinate of the paddle
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return The Y coordinate of the paddle
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return The width of the paddle
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return The height of the paddle
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}