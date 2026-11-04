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
    private static final int HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final double SPEED = 5.0;
    
    /**
     * Constructor to initialize the paddle at a specific position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left or right based on the input direction.
     * 
     * @param direction -1 for left, 1 for right, 0 for no movement
     */
    public void move(int direction) {
        // Calculate new x position
        double newX = x + direction * SPEED;
        
        // Ensure paddle stays within window boundaries
        if (newX < 0) {
            newX = 0;
        } else if (newX > 800 - WIDTH) {
            newX = 800 - WIDTH;
        }
        
        x = newX;
    }
    
    /**
     * Default move method that moves the paddle to the right.
     */
    public void move() {
        move(1);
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
     * Gets the y coordinate of the paddle.
     * 
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
}