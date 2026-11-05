/**
 * Paddle class represents the paddle that the player controls in the Brick Breaker game.
 * The paddle moves horizontally at the bottom of the screen to bounce the ball.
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
     * Constructor to initialize the paddle with default values.
     */
    public Paddle() {
        this.x = 300.0;  // Default x position
        this.y = 550.0;  // Default y position (near bottom of screen)
        this.width = 100.0;  // Default width
        this.height = 10.0;  // Default height
        this.speed = 5.0;  // Default speed
    }

    /**
     * Moves the paddle horizontally.
     * This method updates the paddle's x-coordinate based on its speed.
     */
    public void move() {
        // In a real implementation, this would handle input to move left/right
        // For now, we'll just simulate movement
        this.x += this.speed;
        
        // Simple boundary checking to keep paddle within screen bounds
        // Assuming screen width is 800 pixels
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x > 700) {  // 800 - width = 700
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