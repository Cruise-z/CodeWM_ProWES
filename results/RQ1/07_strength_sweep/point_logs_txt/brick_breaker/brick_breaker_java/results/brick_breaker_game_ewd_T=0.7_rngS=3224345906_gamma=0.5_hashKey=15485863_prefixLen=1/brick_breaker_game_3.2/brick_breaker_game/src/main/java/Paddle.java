/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle within the game boundaries.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double xPosition;
    
    /** The y-coordinate of the paddle's position. */
    private double yPosition;
    
    /** The width of the paddle. */
    private double width;
    
    /** The height of the paddle. */
    private double height;
    
    /** The speed at which the paddle moves. */
    private double speed;

    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle with default values.
     */
    public Paddle() {
        this.xPosition = 0.0;
        this.yPosition = 0.0;
        this.width = 100.0;
        this.height = 10.0;
        this.speed = 5.0;
    }

    /**
     * Moves the paddle horizontally.
     * In a real implementation, this would be called based on player input.
     */
    public void move() {
        // In a real implementation, this would update the paddle's position
        // based on input from the player (e.g., arrow keys or mouse movement)
        // For now, we just simulate movement
        this.xPosition += this.speed;
    }

    /**
     * Gets the current x-coordinate of the paddle.
     *
     * @return the x-coordinate of the paddle
     */
    public double getXPosition() {
        return this.xPosition;
    }

    /**
     * Gets the current y-coordinate of the paddle.
     *
     * @return the y-coordinate of the paddle
     */
    public double getYPosition() {
        return this.yPosition;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public double getHeight() {
        return this.height;
    }
}