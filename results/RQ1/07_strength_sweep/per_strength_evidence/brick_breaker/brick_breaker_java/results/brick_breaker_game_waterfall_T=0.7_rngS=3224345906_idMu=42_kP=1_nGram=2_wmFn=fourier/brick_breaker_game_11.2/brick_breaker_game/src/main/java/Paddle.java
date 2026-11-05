/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final double SPEED = 5.0;
    
    /** Constructor initializes the paddle at the specified position. */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /** Moves the paddle based on game logic. */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll just keep the paddle stationary
        // This method exists to satisfy the design class diagram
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
        return WIDTH;
    }
    
    /** Gets the height of the paddle. */
    public int getHeight() {
        return HEIGHT;
    }
}