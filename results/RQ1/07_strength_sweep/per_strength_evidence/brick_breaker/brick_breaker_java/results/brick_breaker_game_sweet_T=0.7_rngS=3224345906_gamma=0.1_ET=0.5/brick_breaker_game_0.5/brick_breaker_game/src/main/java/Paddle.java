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
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 20;
    
    /** Speed of the paddle movement */
    private static final double SPEED = 5.0;
    
    /**
     * Constructor to initialize the paddle at the specified position.
     * 
     * @param x the x coordinate of the paddle
     * @param y the y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x += SPEED;
    }
    
    /**
     * Updates the paddle position (in a real game, this would be based on input).
     * For now, we'll keep it simple and just return.
     */
    public void move() {
        // In a real implementation, this would respond to input events
        // For now, we'll just return as the movement is handled elsewhere
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * 
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * 
     * @return the y coordinate
     */
    public double getY() {
        return this.y;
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