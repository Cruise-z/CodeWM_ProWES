/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and position within the game area.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Minimum X position (left edge of game area). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right edge of game area minus paddle width). */
    private static final int MAX_X = 800 - WIDTH;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x Initial X coordinate of the paddle.
     * @param y Initial Y coordinate of the paddle.
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the game area.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the game area.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle based on keyboard input.
     * This method is called from the game loop to update paddle position.
     */
    public void move() {
        // In a full implementation, this would handle input from the user
        // For now, we'll leave it as a placeholder
    }
    
    /**
     * Gets the current X coordinate of the paddle.
     * 
     * @return The X coordinate.
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current Y coordinate of the paddle.
     * 
     * @return The Y coordinate.
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return The width.
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return The height.
     */
    public int getHeight() {
        return HEIGHT;
    }
}