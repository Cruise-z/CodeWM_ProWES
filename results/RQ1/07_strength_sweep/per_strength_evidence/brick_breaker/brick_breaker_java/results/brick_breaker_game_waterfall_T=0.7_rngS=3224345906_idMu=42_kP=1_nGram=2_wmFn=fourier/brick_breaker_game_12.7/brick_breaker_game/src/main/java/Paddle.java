/**
 * Paddle class represents the paddle object that the player controls in the Brick Breaker game.
 * It handles the paddle's movement and position within the game window.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 15;
    
    /** Speed at which the paddle moves. */
    private static final double SPEED = 5.0;
    
    /** Minimum X position (left edge of the window). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right edge of the window minus paddle width). */
    private static final int MAX_X = 800 - WIDTH;

    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x Initial X coordinate of the paddle
     * @param y Initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - SPEED);
    }
    
    /**
     * Moves the paddle right.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + SPEED);
    }
    
    /**
     * Default move method that doesn't change position.
     * This can be overridden or extended as needed for input handling.
     */
    public void move() {
        // Default implementation does nothing
        // Movement should be handled by input listeners or controllers
    }
    
    /**
     * Gets the current X coordinate of the paddle.
     *
     * @return X coordinate of the paddle
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current Y coordinate of the paddle.
     *
     * @return Y coordinate of the paddle
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return Width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}