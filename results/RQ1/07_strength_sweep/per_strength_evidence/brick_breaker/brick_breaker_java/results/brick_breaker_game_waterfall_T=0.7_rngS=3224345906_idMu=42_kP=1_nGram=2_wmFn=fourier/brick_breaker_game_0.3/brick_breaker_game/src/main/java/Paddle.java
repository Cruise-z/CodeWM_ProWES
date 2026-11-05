/**
 * Paddle class that represents the player-controlled paddle in the Brick Breaker game.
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
     * Default constructor that initializes the paddle with default values.
     */
    public Paddle() {
        this.x = 300.0;  // Default x position
        this.y = 550.0;  // Default y position
        this.width = 100.0;  // Default width
        this.height = 10.0;  // Default height
        this.speed = 5.0;  // Default speed
    }
    
    /**
     * Moves the paddle to the left.
     * This method updates the paddle's x-coordinate to move it leftward.
     */
    public void moveLeft() {
        this.x -= this.speed;
    }
    
    /**
     * Moves the paddle to the right.
     * This method updates the paddle's x-coordinate to move it rightward.
     */
    public void moveRight() {
        this.x += this.speed;
    }
    
    /**
     * Gets the current x-coordinate of the paddle.
     *
     * @return the x-coordinate of the paddle
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the paddle.
     *
     * @return the y-coordinate of the paddle
     */
    public double getY() {
        return this.y;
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