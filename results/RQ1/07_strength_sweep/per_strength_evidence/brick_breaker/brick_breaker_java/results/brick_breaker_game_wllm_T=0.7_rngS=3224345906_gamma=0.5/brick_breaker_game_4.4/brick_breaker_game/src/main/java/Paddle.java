/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's center. */
    private double x;
    
    /** Y coordinate of the paddle's center. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 15;
    
    /** Speed at which the paddle moves. */
    private static final double SPEED = 5.0;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x Initial x coordinate of the paddle center.
     * @param y Initial y coordinate of the paddle center.
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the paddle based on its current velocity.
     * This method would typically be called in the game loop.
     */
    public void move() {
        // In a full implementation, this would handle input from the user
        // For now, we'll leave it as a placeholder
        // In a real game, this would be updated based on keyboard input
    }
    
    /**
     * Get the current x coordinate of the paddle center.
     * 
     * @return The x coordinate.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the current y coordinate of the paddle center.
     * 
     * @return The y coordinate.
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the width of the paddle.
     * 
     * @return The width.
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Get the height of the paddle.
     * 
     * @return The height.
     */
    public int getHeight() {
        return HEIGHT;
    }
}