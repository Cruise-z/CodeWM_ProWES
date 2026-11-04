/**
 * Paddle class represents the paddle that the player controls in the Brick Breaker game.
 */
public class Paddle {
    /** X coordinate of the paddle's center. */
    private double x;
    
    /** Y coordinate of the paddle's center. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 15;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Constructor initializes the paddle at the specified position. */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /** Moves the paddle based on game logic. */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll just keep the paddle stationary
    }
    
    /** Gets the x coordinate of the paddle. */
    public double getX() {
        return x;
    }
    
    /** Gets the y coordinate of the paddle. */
    public double getY() {
        return y;
    }
    
    /** Gets the width of the paddle. */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /** Gets the height of the paddle. */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}