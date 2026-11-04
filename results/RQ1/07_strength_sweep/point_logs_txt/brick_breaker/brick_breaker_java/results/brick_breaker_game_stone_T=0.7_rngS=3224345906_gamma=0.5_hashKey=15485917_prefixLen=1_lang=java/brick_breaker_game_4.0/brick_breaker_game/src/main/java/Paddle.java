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
     * Constructor initializes the paddle with default values.
     */
    public Paddle() {
        this.x = 350.0;  // Default x position
        this.y = 550.0;  // Default y position
        this.width = 100.0;  // Default width
        this.height = 20.0;  // Default height
        this.speed = 5.0;  // Default speed
    }

    /**
     * Moves the paddle horizontally based on its current speed.
     * This method simulates movement and can be extended to respond to input.
     */
    public void move() {
        // In a real implementation, this would respond to input events
        // For now, we'll just simulate movement
        this.x += this.speed;
        
        // Simple boundary checking to keep paddle within screen bounds
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 800 - this.width) {
            this.x = 800 - this.width;
        }
    }

    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public double getHeight() {
        return this.height;
    }
}