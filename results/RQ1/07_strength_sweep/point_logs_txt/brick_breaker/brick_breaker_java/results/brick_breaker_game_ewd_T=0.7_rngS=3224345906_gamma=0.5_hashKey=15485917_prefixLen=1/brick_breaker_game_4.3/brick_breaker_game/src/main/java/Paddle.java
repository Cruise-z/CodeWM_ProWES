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
     * Constructor initializes the paddle with default properties.
     */
    public Paddle() {
        this.x = 350;      // Default x position (centered horizontally)
        this.y = 550;      // Default y position (near bottom)
        this.width = 100;  // Default width
        this.height = 10;  // Default height
        this.speed = 5;    // Default speed
    }

    /**
     * Moves the paddle left.
     */
    public void moveLeft() {
        this.x -= this.speed;
        // Keep paddle within left boundary
        if (this.x < 0) {
            this.x = 0;
        }
    }

    /**
     * Moves the paddle right.
     */
    public void moveRight() {
        this.x += this.speed;
        // Keep paddle within right boundary (assuming window width of 800)
        if (this.x > 700) {
            this.x = 700;
        }
    }

    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}