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
    private static final double SPEED = 5.0;
    
    /** Minimum X coordinate (left edge of window) */
    private static final int MIN_X = 0;
    
    /** Maximum X coordinate (right edge of window) */
    private static final int MAX_X = 800 - WIDTH;
    
    /**
     * Constructor to initialize the paddle at a given position.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the paddle based on its current velocity.
     * In a real implementation, this would be called repeatedly in the game loop.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll keep the paddle stationary
    }
    
    /**
     * Get the X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the Y coordinate of the paddle.
     *
     * @return Y coordinate
     */
    public double getY() {
        return y;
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
}