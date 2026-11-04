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
    private static final int HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final double SPEED = 5.0;
    
    /** Constructor to initialize the paddle at the specified position */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /** Move the paddle left */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /** Move the paddle right */
    public void moveRight() {
        this.x += SPEED;
    }
    
    /** Update the paddle position (for game loop) */
    public void move() {
        // In a real implementation, this would handle input
        // For now, we'll leave it empty as movement is handled elsewhere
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
        return WIDTH;
    }
    
    /** Get the height of the paddle */
    public int getHeight() {
        return HEIGHT;
    }
}