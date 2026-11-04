/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and rendering.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructor to initialize the paddle at the specified position.
     * 
     * @param x the initial x coordinate of the paddle
     * @param y the initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the paddle horizontally.
     * This method updates the paddle's x coordinate based on its speed.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll just move it left and right in a simple pattern
        // This is just for demonstration purposes
        
        // Simple oscillating movement for demo
        x += PADDLE_SPEED;
        
        // Keep paddle within screen bounds
        if (x < 0) {
            x = 0;
        } else if (x > 800 - PADDLE_WIDTH) {
            x = 800 - PADDLE_WIDTH;
        }
    }
    
    /**
     * Get the x coordinate of the paddle.
     * 
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the paddle.
     * 
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the width of the paddle.
     * 
     * @return the width
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Get the height of the paddle.
     * 
     * @return the height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}