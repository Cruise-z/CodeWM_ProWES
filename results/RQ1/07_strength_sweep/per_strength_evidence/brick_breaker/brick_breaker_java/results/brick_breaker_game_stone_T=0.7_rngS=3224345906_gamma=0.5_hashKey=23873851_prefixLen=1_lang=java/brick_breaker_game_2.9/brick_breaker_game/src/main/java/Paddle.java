/**
 * Paddle class represents the paddle that the player controls in the Brick Breaker game.
 * The paddle moves horizontally at the bottom of the screen.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     *
     * @param x initial x coordinate of the paddle
     * @param y initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally.
     * In a full implementation, this would respond to user input.
     * For this simplified version, it moves the paddle to the right.
     */
    public void move() {
        // Simple movement logic - moves right
        // In a full implementation, this would be controlled by user input
        x += PADDLE_SPEED;
        
        // Keep paddle within game boundaries
        // Note: GAME_WIDTH is defined in Game class
        // This is a simplified implementation
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width of the paddle
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height of the paddle
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}