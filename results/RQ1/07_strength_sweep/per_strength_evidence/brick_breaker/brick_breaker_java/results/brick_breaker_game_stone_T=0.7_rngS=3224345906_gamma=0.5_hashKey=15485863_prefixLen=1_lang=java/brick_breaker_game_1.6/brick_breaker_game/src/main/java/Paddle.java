/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** The x-coordinate of the paddle's top-left corner. */
    private double x;
    
    /** The y-coordinate of the paddle's top-left corner. */
    private double y;
    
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
        this.x = 0;
        this.y = 0;
        this.width = 100;
        this.height = 10;
        this.speed = 5;
    }

    /**
     * Sets the position of the paddle.
     *
     * @param x the x-coordinate of the paddle's top-left corner
     * @param y the y-coordinate of the paddle's top-left corner
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the paddle's top-left corner.
     *
     * @return the x-coordinate of the paddle
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the paddle's top-left corner.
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

    /**
     * Moves the paddle horizontally.
     * This method updates the paddle's x-coordinate based on its speed.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll leave it as a placeholder
    }
}