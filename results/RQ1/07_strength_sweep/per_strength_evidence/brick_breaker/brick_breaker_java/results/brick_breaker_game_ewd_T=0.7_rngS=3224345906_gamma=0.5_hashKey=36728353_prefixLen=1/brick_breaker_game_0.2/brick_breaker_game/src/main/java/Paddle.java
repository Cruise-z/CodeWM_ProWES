/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private int width;
    
    /** Height of the paddle */
    private int height;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 5;
    
    /** Default x position */
    private static final int DEFAULT_X = 350;
    
    /** Default y position */
    private static final int DEFAULT_Y = 550;
    
    /** Default width */
    private static final int DEFAULT_WIDTH = 100;
    
    /** Default height */
    private static final int DEFAULT_HEIGHT = 10;
    
    /**
     * Constructor for Paddle class.
     * Initializes the paddle with default values.
     */
    public Paddle() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Moves the paddle.
     * In a real implementation, this would be called based on user input.
     * For this basic implementation, it moves the paddle to the right.
     */
    public void move() {
        // Simple movement logic - moves right
        x += PADDLE_SPEED;
        
        // Keep paddle within screen bounds
        if (x > 800 - width) {
            x = 800 - width;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}