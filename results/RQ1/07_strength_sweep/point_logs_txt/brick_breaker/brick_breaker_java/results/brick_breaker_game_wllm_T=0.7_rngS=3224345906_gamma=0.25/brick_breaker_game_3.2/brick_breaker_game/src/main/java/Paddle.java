/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double x;
    
    /** The y-coordinate of the paddle's position. */
    private double y;
    
    /** The width of the paddle. */
    private double width;
    
    /** The height of the paddle. */
    private double height;
    
    /** The speed at which the paddle moves. */
    private double speed;

    /**
     * Constructs a new Paddle with default properties.
     */
    public Paddle() {
        this.x = 300.0;
        this.y = 550.0;
        this.width = 100.0;
        this.height = 10.0;
        this.speed = 5.0;
    }

    /**
     * Moves the paddle based on user input.
     * This method would typically respond to keyboard events,
     * but for this implementation we just simulate movement.
     */
    public void move() {
        // In a real implementation, this would respond to input events
        // For now, we'll just move it slightly to demonstrate functionality
        this.x += this.speed;
        
        // Simple boundary checking to keep paddle within screen bounds
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 700) { // Assuming screen width is 800
            this.x = 700;
        }
    }
}