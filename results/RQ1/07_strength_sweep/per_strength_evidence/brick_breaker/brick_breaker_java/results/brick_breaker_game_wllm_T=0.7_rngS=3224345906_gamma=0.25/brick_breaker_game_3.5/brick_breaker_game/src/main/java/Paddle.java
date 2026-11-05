/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** The current x-coordinate of the paddle. */
    private double x;
    
    /** The current y-coordinate of the paddle. */
    private double y;
    
    /** The width of the paddle. */
    private double width;
    
    /** The height of the paddle. */
    private double height;
    
    /** The speed at which the paddle moves. */
    private double speed;

    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle with default properties.
     */
    public Paddle() {
        this.x = 300.0;  // Default x position
        this.y = 550.0;  // Default y position
        this.width = 100.0;  // Default width
        this.height = 10.0;  // Default height
        this.speed = 5.0;  // Default speed
    }

    /**
     * Moves the paddle left or right based on user input.
     * This method updates the paddle's x-coordinate.
     */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll simulate movement
        this.x += this.speed;
    }

    /**
     * Resets the paddle to its initial position.
     * This method is called at the beginning of each game session.
     */
    public void resetPosition() {
        this.x = 300.0;
        this.y = 550.0;
    }
}