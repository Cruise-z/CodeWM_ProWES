/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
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
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Minimum X position allowed for the paddle. */
    private static final int MIN_X = 0;
    
    /** Maximum X position allowed for the paddle. */
    private static final int MAX_X = 800 - WIDTH; // Assuming window width is 800
    
    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x Initial X coordinate of the paddle.
     * @param y Initial Y coordinate of the paddle.
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on its current velocity.
     * This method is called every frame to update the paddle's position.
     */
    public void move() {
        // In a full implementation, this would handle input from the user
        // For now, we'll leave it as a placeholder
    }
    
    /**
     * Gets the current X coordinate of the paddle.
     *
     * @return The X coordinate of the paddle.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the paddle.
     *
     * @return The Y coordinate of the paddle.
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return The width of the paddle.
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return The height of the paddle.
     */
    public int getHeight() {
        return HEIGHT;
    }
}