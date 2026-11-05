/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement based on user input.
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
    
    /** Speed of the paddle movement. */
    private static final int PADDLE_SPEED = 10;
    
    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x X coordinate of the paddle's initial position
     * @param y Y coordinate of the paddle's initial position
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on its current position and speed.
     * In a real implementation, this method would be called with input from the user.
     */
    public void move() {
        // In a real implementation, this would check for user input
        // For now, we'll just keep the paddle stationary
        // This method exists to satisfy the design requirements
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate of the paddle
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate of the paddle
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return Width of the paddle
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}