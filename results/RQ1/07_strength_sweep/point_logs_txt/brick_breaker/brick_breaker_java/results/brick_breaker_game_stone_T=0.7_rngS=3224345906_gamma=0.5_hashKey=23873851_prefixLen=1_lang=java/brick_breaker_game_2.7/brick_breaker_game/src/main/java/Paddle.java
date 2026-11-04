/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double x;
    
    /** The y-coordinate of the paddle's position. */
    private double y;
    
    /** The width of the paddle. */
    private final double width;
    
    /** The height of the paddle. */
    private final double height;
    
    /** The speed at which the paddle moves. */
    private final double speed;

    /**
     * Constructor to initialize the paddle with default values.
     */
    public Paddle() {
        this.x = 300.0; // Default x position
        this.y = 550.0; // Default y position
        this.width = 100.0; // Default width
        this.height = 20.0; // Default height
        this.speed = 5.0; // Default speed
    }

    /**
     * Moves the paddle horizontally.
     * This method updates the paddle's x-coordinate based on its speed.
     */
    public void move() {
        // In a full implementation, this would handle input to move left/right
        // For now, we'll simulate movement by moving right
        this.x += speed;
        
        // Simple boundary checking - reset position if it goes off screen
        if (this.x > 700.0) { // Assuming window width is 800
            this.x = 0.0;
        }
    }

    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public double getWidth() {
        return width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public double getHeight() {
        return height;
    }
}