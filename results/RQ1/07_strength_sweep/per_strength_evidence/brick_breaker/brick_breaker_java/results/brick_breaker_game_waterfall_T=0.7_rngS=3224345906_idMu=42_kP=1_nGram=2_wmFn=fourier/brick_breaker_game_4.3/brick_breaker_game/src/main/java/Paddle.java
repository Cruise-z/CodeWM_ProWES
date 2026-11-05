/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and position within the game area.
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
     * Constructor initializes the paddle at the specified position.
     *
     * @param x Initial X coordinate of the paddle
     * @param y Initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on its current position and speed.
     * In a real implementation, this would respond to user input.
     */
    public void move() {
        // In a real implementation, this would check for input events
        // For now, we'll just keep the paddle stationary
        // This method exists to satisfy the design interface
    }
    
    /**
     * Gets the current X coordinate of the paddle.
     *
     * @return X coordinate of the paddle
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the paddle.
     *
     * @return Y coordinate of the paddle
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return Width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}