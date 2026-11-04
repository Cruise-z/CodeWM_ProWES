/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private int x;
    
    /** The y-coordinate of the paddle's position. */
    private int y;
    
    /** The width of the paddle. */
    private int width;
    
    /** The height of the paddle. */
    private int height;
    
    /** The speed at which the paddle moves. */
    private int speed;

    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle with default properties.
     */
    public Paddle() {
        this.x = 300; // Default x position
        this.y = 550; // Default y position
        this.width = 100; // Default width
        this.height = 10; // Default height
        this.speed = 5; // Default speed
    }

    /**
     * Moves the paddle left.
     * This method updates the paddle's x-coordinate to move it leftward.
     */
    public void moveLeft() {
        this.x -= this.speed;
    }

    /**
     * Moves the paddle right.
     * This method updates the paddle's x-coordinate to move it rightward.
     */
    public void moveRight() {
        this.x += this.speed;
    }

    /**
     * Resets the paddle to its initial position.
     * This method sets the paddle's position back to the default starting point.
     */
    public void resetPosition() {
        this.x = 300;
        this.y = 550;
    }

    /**
     * Gets the current x-coordinate of the paddle.
     *
     * @return the x-coordinate of the paddle
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y-coordinate of the paddle.
     *
     * @return the y-coordinate of the paddle
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public int getHeight() {
        return this.height;
    }
}