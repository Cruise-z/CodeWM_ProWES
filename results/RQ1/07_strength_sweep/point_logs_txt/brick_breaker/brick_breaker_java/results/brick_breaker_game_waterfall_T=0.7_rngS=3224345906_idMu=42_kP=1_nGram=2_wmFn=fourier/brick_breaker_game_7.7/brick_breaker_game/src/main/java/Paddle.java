/**
 * Paddle class represents the paddle that the player controls in the Brick Breaker game.
 * It handles the paddle's movement and position.
 */
public class Paddle {
    /** X coordinate of the paddle's center. */
    private double x;
    
    /** Y coordinate of the paddle's center. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 15;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Minimum X position for the paddle (left edge). */
    private static final int MIN_X = PADDLE_WIDTH / 2;
    
    /** Maximum X position for the paddle (right edge). */
    private static final int MAX_X = 800 - PADDLE_WIDTH / 2;
    
    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x initial X coordinate of the paddle's center
     * @param y initial Y coordinate of the paddle's center
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on its current position and speed.
     * This method should be called every frame to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll just keep the paddle stationary
        // In a complete implementation, this might handle keyboard input or AI movement
    }
    
    /**
     * Gets the X coordinate of the paddle's center.
     *
     * @return X coordinate of the paddle's center
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle's center.
     *
     * @return Y coordinate of the paddle's center
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width of the paddle
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height of the paddle
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}