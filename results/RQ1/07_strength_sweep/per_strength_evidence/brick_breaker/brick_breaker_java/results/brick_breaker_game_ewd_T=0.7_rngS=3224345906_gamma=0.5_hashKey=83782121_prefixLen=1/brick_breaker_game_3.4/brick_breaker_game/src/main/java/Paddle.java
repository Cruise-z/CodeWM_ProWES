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
     * @param x initial x coordinate of the paddle
     * @param y initial y coordinate of the paddle
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle.
     * In a full implementation, this would respond to user input.
     * For now, it moves the paddle to the right.
     */
    public void move() {
        // Move the paddle to the right
        x += SPEED;
        
        // Keep the paddle within the window boundaries
        if (x < 0) {
            x = 0;
        }
        
        // Assuming window width is 800 (from Game class)
        if (x > 800 - WIDTH) {
            x = 800 - WIDTH;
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