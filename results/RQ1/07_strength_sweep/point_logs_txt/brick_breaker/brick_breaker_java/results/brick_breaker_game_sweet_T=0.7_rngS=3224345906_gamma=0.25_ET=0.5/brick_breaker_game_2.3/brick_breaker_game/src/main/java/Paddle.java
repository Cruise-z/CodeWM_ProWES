/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position within the game area.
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
    
    /** Minimum X position allowed for the paddle. */
    private static final int MIN_X = 0;
    
    /** Maximum X position allowed for the paddle. */
    private static final int MAX_X = 800 - WIDTH;

    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x initial X coordinate of the paddle
     * @param y initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the game boundaries.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - SPEED);
    }

    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the game boundaries.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + SPEED);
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
     * @return width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Moves the paddle based on input.
     * This method would typically be called in the game loop to update
     * the paddle's position based on user input.
     */
    public void move() {
        // Placeholder for movement logic that would be driven by user input
        // In a full implementation, this would be called with actual input handling
    }
}