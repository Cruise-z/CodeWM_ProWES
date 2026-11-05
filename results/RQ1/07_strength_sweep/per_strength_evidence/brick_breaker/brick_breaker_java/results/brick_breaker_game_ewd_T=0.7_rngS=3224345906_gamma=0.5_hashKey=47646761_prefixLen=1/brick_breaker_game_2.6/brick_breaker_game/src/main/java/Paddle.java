/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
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
    
    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x the x-coordinate of the paddle
     * @param y the y-coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally.
     * This method updates the paddle's x-coordinate based on its current position
     * and the defined move speed.
     */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll just simulate movement
        x += MOVE_SPEED;
        
        // Keep paddle within window bounds
        if (x < 0) {
            x = 0;
        }
        
        // Assuming window width is 800 (from Game class)
        if (x > 800 - WIDTH) {
            x = 800 - WIDTH;
        }
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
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