/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and position within the game window.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves */
    private static final int SPEED = 5;
    
    /** Minimum X coordinate (left edge of the window) */
    private static final int MIN_X = 0;
    
    /** Maximum X coordinate (right edge of the window) */
    private static final int MAX_X = 800 - WIDTH;
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x the initial X coordinate
     * @param y the initial Y coordinate
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the window boundaries.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the window boundaries.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + SPEED);
    }
    
    /**
     * Moves the paddle based on input.
     * This method should be called in the game loop to update paddle position.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll leave it empty as the movement is handled elsewhere
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return the X coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return the Y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}