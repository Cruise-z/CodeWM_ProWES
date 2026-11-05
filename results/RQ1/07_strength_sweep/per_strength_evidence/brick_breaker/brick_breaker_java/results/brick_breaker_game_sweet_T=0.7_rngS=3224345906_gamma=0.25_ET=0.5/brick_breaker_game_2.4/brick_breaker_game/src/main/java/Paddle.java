/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * The paddle is controlled by the player and can move left and right.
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
        this.x = 300.0;  // Default x position
        this.y = 550.0;  // Default y position
        this.width = 100.0;  // Default width
        this.height = 10.0;  // Default height
        this.speed = 5.0;  // Default speed
    }

    /**
     * Moves the paddle based on its current state.
     * This method would typically handle input from the player,
     * but for this implementation, it moves the paddle to a fixed position.
     */
    public void move() {
        // In a real implementation, this would respond to player input
        // For now, we'll just move it slightly to demonstrate movement
        this.x += this.speed;
        
        // Simple boundary check to keep paddle within screen bounds
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 700) {  // Assuming screen width is 800
            this.x = 700;
        }
    }
}