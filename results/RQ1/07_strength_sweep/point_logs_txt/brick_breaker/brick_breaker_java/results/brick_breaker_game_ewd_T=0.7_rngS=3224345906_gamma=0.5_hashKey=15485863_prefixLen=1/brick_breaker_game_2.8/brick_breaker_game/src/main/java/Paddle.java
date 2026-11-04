/**
 * Paddle class that represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the movement of the paddle based on user input.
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
        this.x = 0.0;
        this.y = 0.0;
        this.width = 100.0;
        this.height = 10.0;
        this.speed = 5.0;
    }

    /**
     * Moves the paddle horizontally based on the game logic.
     * In a real implementation, this would respond to user input.
     */
    public void move() {
        // In a real implementation, this would move the paddle based on user input
        // For now, we'll just simulate some movement
        this.x += this.speed;
        
        // Simple boundary checking to keep paddle within screen bounds
        // Assuming screen width is 800 units for this example
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 700) { // 800 - width
            this.x = 700;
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