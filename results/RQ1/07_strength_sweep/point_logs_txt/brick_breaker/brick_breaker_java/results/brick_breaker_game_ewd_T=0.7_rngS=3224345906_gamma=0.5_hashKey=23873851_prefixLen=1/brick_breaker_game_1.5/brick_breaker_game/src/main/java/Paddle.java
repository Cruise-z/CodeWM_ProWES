/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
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
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x the initial x-coordinate of the paddle
     * @param y the initial y-coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally.
     * In a full implementation, this would be called based on user input.
     */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll just keep the paddle stationary
    }
    
    /**
     * Gets the current x-coordinate of the paddle.
     *
     * @return the x-coordinate of the paddle
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the paddle.
     *
     * @return the y-coordinate of the paddle
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}