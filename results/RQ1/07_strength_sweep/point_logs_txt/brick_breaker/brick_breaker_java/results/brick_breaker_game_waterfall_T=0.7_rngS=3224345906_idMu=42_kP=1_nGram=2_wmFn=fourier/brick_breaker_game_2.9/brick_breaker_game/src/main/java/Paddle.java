/**
 * Paddle class that represents the paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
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
    
    /** Default constructor for the Paddle class. */
    public Paddle() {
        this.x = 0.0;
        this.y = 0.0;
        this.width = 100.0;
        this.height = 10.0;
        this.speed = 5.0;
    }
    
    /**
     * Moves the paddle based on its current position and speed.
     * In a real implementation, this would respond to user input.
     */
    public void move() {
        // For now, we'll just increment the x position
        // In a full implementation, this would be controlled by user input
        this.x += speed;
        
        // Simple boundary checking to keep paddle within screen
        if (this.x < 0) {
            this.x = 0;
        }
        // Note: No right boundary check here for simplicity
    }
}