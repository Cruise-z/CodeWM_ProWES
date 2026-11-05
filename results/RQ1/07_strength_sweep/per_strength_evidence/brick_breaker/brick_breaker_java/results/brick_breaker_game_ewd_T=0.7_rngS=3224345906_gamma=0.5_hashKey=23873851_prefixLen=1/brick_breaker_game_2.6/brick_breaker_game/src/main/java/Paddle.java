/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement logic.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x initial X coordinate of the paddle
     * @param y initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on its current velocity.
     * In a full implementation, this would handle input from the user.
     * For now, it demonstrates the basic movement logic.
     */
    public void move() {
        // In a full implementation, this would check for input events
        // and adjust the paddle's position accordingly
        
        // For now, we'll simulate movement by moving it slightly
        // This is just a placeholder for the actual movement logic
        this.x += SPEED;
        
        // Keep paddle within game boundaries (simplified)
        // In a real implementation, this should be bounded by game width
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 800 - WIDTH) {
            this.x = 800 - WIDTH;
        }
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return the Y coordinate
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