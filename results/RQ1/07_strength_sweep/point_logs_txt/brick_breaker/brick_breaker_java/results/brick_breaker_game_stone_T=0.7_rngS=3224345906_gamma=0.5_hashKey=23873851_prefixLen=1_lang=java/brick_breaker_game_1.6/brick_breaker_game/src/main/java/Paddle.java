/**
 * Paddle class represents the paddle that the player controls.
 * This class handles the movement of the paddle.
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
     * Default constructor to initialize the paddle with default values.
     */
    public Paddle() {
        this.x = 0.0;
        this.y = 0.0;
        this.width = 100.0;
        this.height = 10.0;
        this.speed = 5.0;
    }

    /**
     * Moves the paddle horizontally.
     * In a full implementation, this would respond to user input.
     */
    public void move() {
        // In a real implementation, this would be controlled by user input
        // For now, we'll just simulate movement
        this.x += this.speed;
    }
}