/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle within the game boundaries.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private int y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;
    
    /** Minimum X coordinate (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum X coordinate (right boundary). */
    private static final int MAX_X = 800 - WIDTH; // Assuming game width is 800
    
    /**
     * Constructs a new Paddle at the specified position.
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
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + SPEED);
    }
    
    /**
     * Updates the paddle position (in a real game, this would be called every frame).
     * Currently, this method does nothing as movement is handled by input events.
     */
    public void move() {
        // Movement logic would be handled by input events in a full implementation
        // For now, this is a placeholder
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