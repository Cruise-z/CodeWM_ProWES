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
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final double SPEED = 5.0;
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x initial x coordinate of the paddle
     * @param y initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally.
     * This method updates the paddle's x position based on its current velocity.
     */
    public void move() {
        // In a full implementation, this would handle input from the user
        // For now, we'll leave it as a placeholder
    }
    
    /**
     * Gets the current x coordinate of the paddle.
     *
     * @return x coordinate of the paddle
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the paddle.
     *
     * @return y coordinate of the paddle
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}