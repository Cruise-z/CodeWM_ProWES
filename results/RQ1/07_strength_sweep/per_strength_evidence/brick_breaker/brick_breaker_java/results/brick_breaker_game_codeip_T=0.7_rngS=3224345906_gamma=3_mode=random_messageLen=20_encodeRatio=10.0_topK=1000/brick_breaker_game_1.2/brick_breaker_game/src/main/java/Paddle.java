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
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final double PADDLE_SPEED = 8.0;
    
    /**
     * Constructor to initialize the paddle at a given position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally.
     * This is a placeholder method that would typically be called
     * with input from the game's event system.
     */
    public void move() {
        // In a real implementation, this would handle keyboard input
        // For now, we'll keep the paddle stationary
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * 
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Sets the x coordinate of the paddle.
     * 
     * @param x new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * 
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Sets the y coordinate of the paddle.
     * 
     * @param y new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return paddle width
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return paddle height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}