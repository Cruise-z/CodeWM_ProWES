/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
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
     * @param x the initial x coordinate of the paddle
     * @param y the initial y coordinate of the paddle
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
     * Updates the paddle's position.
     * In a real implementation, this would be called in the game loop.
     */
    public void move() {
        // In a real implementation, input handling would determine direction
        // For now, we'll leave this empty as the movement is handled elsewhere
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