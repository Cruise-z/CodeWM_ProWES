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
    private static final double PADDLE_SPEED = 5.0;
    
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
     * In a real implementation, this would respond to user input.
     * For now, it moves the paddle to the right.
     */
    public void move() {
        // Simple movement logic - moving right
        // In a full implementation, this would be controlled by user input
        this.x += PADDLE_SPEED;
        
        // Keep the paddle within the game boundaries
        // Assuming the game width is 800 (from Game.java)
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 800 - PADDLE_WIDTH) {
            this.x = 800 - PADDLE_WIDTH;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * 
     * @return x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * 
     * @return y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return paddle width
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return paddle height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}