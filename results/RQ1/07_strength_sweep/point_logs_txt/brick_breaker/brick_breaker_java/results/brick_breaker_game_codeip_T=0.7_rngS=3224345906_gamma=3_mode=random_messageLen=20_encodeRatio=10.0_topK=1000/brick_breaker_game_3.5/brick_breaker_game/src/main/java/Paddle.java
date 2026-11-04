/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement logic.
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
     * Constructor to initialize the paddle with default values.
     */
    public Paddle() {
        this.x = 300; // Default x position
        this.y = 550; // Default y position
        this.width = 100; // Default width
        this.height = 10; // Default height
        this.speed = 5; // Default speed
    }

    /**
     * Moves the paddle based on its current position and speed.
     */
    public void move() {
        // In a real implementation, this would handle user input
        // For now, we'll just simulate movement
        this.x += speed;
        
        // Simple boundary checking to keep paddle within screen bounds
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 700) { // Assuming screen width is 800
            this.x = 700;
        }
    }
}