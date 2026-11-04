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
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x the initial x coordinate of the paddle
     * @param y the initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on its current velocity.
     * In a full implementation, this would handle input events.
     * For this simplified version, it just moves the paddle horizontally.
     */
    public void move() {
        // In a full implementation, input handling would determine the direction
        // For now, we'll simulate movement by moving left and right
        // This is a placeholder for actual input handling
        x += PADDLE_SPEED;
        
        // Simple boundary checking - wrap around the screen
        if (x > 800 - PADDLE_WIDTH) {
            x = 800 - PADDLE_WIDTH;
        } else if (x < 0) {
            x = 0;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public double getY() {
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