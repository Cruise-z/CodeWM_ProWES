/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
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
    
    /** Speed at which the paddle moves */
    private static final int MOVE_SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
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
     * 
     * @param direction -1 for left, 1 for right, 0 for no movement
     */
    public void move(int direction) {
        // Move the paddle based on direction
        if (direction == -1) {
            // Move left
            x -= MOVE_SPEED;
        } else if (direction == 1) {
            // Move right
            x += MOVE_SPEED;
        }
        
        // Keep the paddle within the window bounds
        if (x < 0) {
            x = 0;
        }
        
        if (x > 800 - WIDTH) {
            x = 800 - WIDTH;
        }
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