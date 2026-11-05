/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle within the game boundaries.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Minimum X position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right boundary). */
    private static final int MAX_X = 800 - PADDLE_WIDTH;
    
    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + PADDLE_SPEED);
    }
    
    /**
     * Default move method that doesn't change position.
     * In a real implementation, this would be replaced with actual movement logic
     * based on input events.
     */
    public void move() {
        // In a real implementation, this would respond to keyboard input
        // For now, it does nothing to represent no movement
    }
    
    /**
     * Gets the current X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current Y coordinate of the paddle.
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