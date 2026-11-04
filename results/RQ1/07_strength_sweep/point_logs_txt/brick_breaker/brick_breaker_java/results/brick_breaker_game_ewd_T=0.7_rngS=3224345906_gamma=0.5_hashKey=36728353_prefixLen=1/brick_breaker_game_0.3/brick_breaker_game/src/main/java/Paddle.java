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
    
    /** Default x position of the paddle */
    private static final int DEFAULT_X = 350;
    
    /** Default y position of the paddle */
    private static final int DEFAULT_Y = 550;
    
    /** Default width of the paddle */
    private static final int DEFAULT_WIDTH = 100;
    
    /** Default height of the paddle */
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
     * Moves the paddle horizontally.
     * This method updates the paddle's x position based on its speed.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll just move it slowly to the right
        this.x += PADDLE_SPEED;
        
        // Keep the paddle within the screen boundaries
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 800 - this.width) {
            this.x = 800 - this.width;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the paddle.
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}