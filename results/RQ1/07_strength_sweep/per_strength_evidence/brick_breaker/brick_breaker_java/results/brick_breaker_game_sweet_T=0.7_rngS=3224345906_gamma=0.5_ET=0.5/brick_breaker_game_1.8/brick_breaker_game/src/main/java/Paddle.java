/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and rendering.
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
    private static final double PADDLE_SPEED = 5.0;
    
    /** Constructor to initialize the paddle at the specified position */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /** Move the paddle left */
    public void moveLeft() {
        this.x -= PADDLE_SPEED;
    }
    
    /** Move the paddle right */
    public void moveRight() {
        this.x += PADDLE_SPEED;
    }
    
    /** Update the paddle position (placeholder for future implementation) */
    public void move() {
        // In a real implementation, this might include boundary checking
        // and other movement logic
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
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /** Get the height of the paddle */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}