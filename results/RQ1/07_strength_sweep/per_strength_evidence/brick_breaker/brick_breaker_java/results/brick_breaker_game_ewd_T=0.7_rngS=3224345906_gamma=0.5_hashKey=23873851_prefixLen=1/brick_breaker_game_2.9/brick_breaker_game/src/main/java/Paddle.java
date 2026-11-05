/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /**
     * Constructor for the Paddle class.
     *
     * @param x initial x coordinate of the paddle
     * @param y initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally based on its current position.
     * In a full implementation, this would respond to user input.
     * For now, it moves the paddle in a simple pattern.
     */
    public void move() {
        // Simple movement logic - in a real implementation,
        // this would be controlled by user input
        this.x += PADDLE_SPEED;
        
        // Bounce off the right edge
        if (this.x + PADDLE_WIDTH > 800) {
            this.x = 800 - PADDLE_WIDTH;
        }
        // Bounce off the left edge
        else if (this.x < 0) {
            this.x = 0;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate of the paddle
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate of the paddle
     */
    public double getY() {
        return this.y;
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