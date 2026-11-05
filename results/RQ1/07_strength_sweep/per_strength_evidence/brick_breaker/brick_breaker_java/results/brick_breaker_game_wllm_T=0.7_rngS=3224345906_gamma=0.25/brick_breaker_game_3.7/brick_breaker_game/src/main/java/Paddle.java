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
     * Moves the paddle based on its current position and speed.
     * This method updates the paddle's x-coordinate to simulate movement.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll just simulate movement
        x += speed;
        
        // Simple boundary check to keep paddle within screen bounds
        if (x < 0) {
            x = 0;
        } else if (x > 700) {  // Assuming screen width is 800
            x = 700;
        }
    }

    /**
     * Resets the paddle to its initial position.
     * This method is called when initializing or restarting the game.
     */
    public void resetPosition() {
        this.x = 300.0;
        this.y = 550.0;
    }

    // Getters for paddle properties
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}