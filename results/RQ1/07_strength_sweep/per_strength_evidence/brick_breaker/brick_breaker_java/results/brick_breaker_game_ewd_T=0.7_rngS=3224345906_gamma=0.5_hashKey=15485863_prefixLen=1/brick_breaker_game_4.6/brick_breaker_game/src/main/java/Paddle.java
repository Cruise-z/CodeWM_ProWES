/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the movement of the paddle.
 */
public class Paddle {
    /** The x-coordinate of the paddle */
    private int x;
    
    /** The y-coordinate of the paddle */
    private int y;
    
    /** The width of the paddle */
    private int width;
    
    /** The height of the paddle */
    private int height;
    
    /** The speed at which the paddle moves */
    private int speed;

    /**
     * Default constructor for Paddle.
     * Initializes the paddle with default values.
     */
    public Paddle() {
        this.x = 350;      // Default x position
        this.y = 550;      // Default y position
        this.width = 100;  // Default width
        this.height = 10;  // Default height
        this.speed = 5;    // Default speed
    }

    /**
     * Moves the paddle.
     * In a real implementation, this would handle input to move the paddle left or right.
     */
    public void move() {
        // For simplicity in this basic implementation,
        // we'll just move the paddle horizontally
        // In a full implementation, this would respond to user input
        this.x += this.speed;
        
        // Simple boundary checking to keep paddle within screen bounds
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 700) { // Assuming screen width is 800
            this.x = 700;
        }
    }

    // Getters for testing and potential future use
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }
}