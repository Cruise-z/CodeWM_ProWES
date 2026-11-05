/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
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
    private static final int SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x initial X coordinate
     * @param y initial Y coordinate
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
        // Simple movement logic - move right
        x += SPEED;
        
        // Keep paddle within window bounds
        if (x < 0) {
            x = 0;
        }
        // Assuming WINDOW_WIDTH is accessible, but since it's not defined here,
        // we'll use a reasonable default or constant
        // For now, we'll assume a large enough boundary to prevent going off-screen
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