/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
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
    
    /** Speed of the paddle movement */
    private static final double SPEED = 5.0;
    
    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the paddle.
     * This method would typically handle input to move the paddle,
     * but for simplicity we're just moving it horizontally.
     */
    public void move() {
        // In a full implementation, this would respond to keyboard input
        // For now, we'll just move it left and right in a simple pattern
        this.x += SPEED;
        
        // Simple boundary checking to keep paddle within screen
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 800 - WIDTH) {
            this.x = 800 - WIDTH;
        }
    }
    
    /**
     * Get the x coordinate of the paddle.
     *
     * @return x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Get the y coordinate of the paddle.
     *
     * @return y coordinate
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
}