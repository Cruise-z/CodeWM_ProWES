/**
 * Paddle class that represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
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
    
    /** Minimum X position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right boundary). */
    private static final int MAX_X = 800 - PADDLE_WIDTH;
    
    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle right.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + PADDLE_SPEED);
    }
    
    /**
     * Updates the paddle's position (in a real game this might be called every frame).
     */
    public void move() {
        // For now, we don't do anything here since movement is handled by input events
        // In a full implementation, this could handle continuous movement
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate
     */
    public double getY() {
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