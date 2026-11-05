/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and position within the game window.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves */
    private static final double MOVE_SPEED = 5.0;
    
    /** Minimum X coordinate (left boundary) */
    private static final int MIN_X = 0;
    
    /** Maximum X coordinate (right boundary) */
    private static final int MAX_X = 800 - WIDTH;
    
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
     * Move the paddle to the left.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - MOVE_SPEED);
    }
    
    /**
     * Move the paddle to the right.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + MOVE_SPEED);
    }
    
    /**
     * Get the current X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Get the current Y coordinate of the paddle.
     *
     * @return Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Get the width of the paddle.
     *
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Get the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Move the paddle (placeholder method for game loop).
     * In a real implementation, this would be called every frame.
     */
    public void move() {
        // In a real implementation, this would handle input and move the paddle
        // For now, it's a placeholder
    }
}