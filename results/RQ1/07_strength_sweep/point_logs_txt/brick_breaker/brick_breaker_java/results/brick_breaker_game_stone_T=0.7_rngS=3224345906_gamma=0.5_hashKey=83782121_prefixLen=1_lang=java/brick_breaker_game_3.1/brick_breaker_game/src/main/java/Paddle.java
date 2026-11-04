/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final int SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle.
     * In a full implementation, this would respond to user input.
     * For now, it moves the paddle horizontally.
     */
    public void move() {
        // Simple horizontal movement logic
        // In a real game, this would be controlled by user input
        x += SPEED;
        
        // Bounce off the right edge
        if (x + WIDTH > 800) {
            x = 800 - WIDTH;
        }
        
        // Bounce off the left edge
        if (x < 0) {
            x = 0;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * 
     * @return y coordinate
     */
    public int getY() {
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