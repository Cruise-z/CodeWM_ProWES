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
        this.height = 20; // Default height
        this.speed = 5; // Default speed
    }

    /**
     * Moves the paddle based on game logic.
     * In a real implementation, this would respond to user input.
     */
    public void move() {
        // In a more complete implementation, this would handle user input
        // For now, we'll just keep the paddle stationary
        // This method could be expanded to handle left/right movement
    }
}