/**
 * Paddle class that represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Minimum X position the paddle can reach. */
    private static final int MIN_X = 0;
    
    /** Maximum X position the paddle can reach. */
    private static final int MAX_X = 800 - PADDLE_WIDTH;
    
    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x the initial X coordinate of the paddle
     * @param y the initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the paddle left.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - PADDLE_SPEED);
    }
    
    /**
     * Move the paddle right.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + PADDLE_SPEED);
    }
    
    /**
     * Move the paddle based on input direction.
     * This method is intended to be called in the game loop
     * to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this would check for input
        // For now, we'll leave it empty as the movement is handled elsewhere
    }
    
    /**
     * Get the X coordinate of the paddle.
     *
     * @return the X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Get the Y coordinate of the paddle.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Get the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Get the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}