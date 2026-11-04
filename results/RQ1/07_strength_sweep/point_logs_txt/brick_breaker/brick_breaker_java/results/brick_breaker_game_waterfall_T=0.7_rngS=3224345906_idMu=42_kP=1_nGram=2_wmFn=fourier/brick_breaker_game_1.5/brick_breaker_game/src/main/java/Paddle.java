/**
 * Paddle class that represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x the x coordinate of the paddle's top-left corner
     * @param y the y coordinate of the paddle's top-left corner
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on user input.
     * In a real implementation, this method would respond to keyboard input.
     * For this simplified version, it just moves the paddle horizontally.
     */
    public void move() {
        // In a real implementation, this would check for input events
        // For now, we'll just move it to demonstrate the concept
        x += PADDLE_SPEED;
        
        // Simple boundary checking to keep paddle within game area
        if (x < 0) {
            x = 0;
        } else if (x + PADDLE_WIDTH > 800) {  // Assuming GAME_WIDTH = 800
            x = 800 - PADDLE_WIDTH;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}