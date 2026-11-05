/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position within the game window.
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
    private static final int SPEED = 5;
    
    /** Minimum X position (left boundary of the game window). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right boundary of the game window). */
    private static final int MAX_X = 800 - WIDTH; // Assuming window width is 800
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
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
     * Ensures the paddle doesn't move outside the game window boundaries.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - SPEED);
    }
    
    /**
     * Moves the paddle right.
     * Ensures the paddle doesn't move outside the game window boundaries.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + SPEED);
    }
    
    /**
     * Updates the paddle's position.
     * This method would typically be called in the game loop to update the paddle's state.
     */
    public void move() {
        // In a real implementation, this might handle continuous movement
        // For now, we just keep the current position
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
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
}