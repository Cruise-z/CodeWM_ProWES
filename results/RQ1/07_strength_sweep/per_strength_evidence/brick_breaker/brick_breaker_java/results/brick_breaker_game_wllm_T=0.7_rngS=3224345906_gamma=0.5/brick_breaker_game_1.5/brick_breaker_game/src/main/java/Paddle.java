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
    private double width;
    
    /** Height of the paddle */
    private double height;
    
    /** Speed of the paddle movement */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Constructor to initialize the paddle */
    public Paddle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /** Move the paddle left */
    public void moveLeft() {
        this.x -= PADDLE_SPEED;
    }
    
    /** Move the paddle right */
    public void moveRight() {
        this.x += PADDLE_SPEED;
    }
    
    /** Update the paddle position (placeholder for future enhancements) */
    public void move() {
        // In a real implementation, this might include input handling
        // For now, it's a placeholder
    }
    
    /** Get the X coordinate of the paddle */
    public double getX() {
        return this.x;
    }
    
    /** Get the Y coordinate of the paddle */
    public double getY() {
        return this.y;
    }
    
    /** Get the width of the paddle */
    public double getWidth() {
        return this.width;
    }
    
    /** Get the height of the paddle */
    public double getHeight() {
        return this.height;
    }
}