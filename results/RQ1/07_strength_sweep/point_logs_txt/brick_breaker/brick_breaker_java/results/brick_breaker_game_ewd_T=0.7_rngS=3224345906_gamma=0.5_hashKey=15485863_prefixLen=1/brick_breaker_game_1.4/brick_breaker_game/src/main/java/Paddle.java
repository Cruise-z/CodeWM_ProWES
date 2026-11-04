/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement logic.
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
     * Initializes the paddle with default dimensions and position.
     */
    public Paddle() {
        this.x = 350;
        this.y = 550;
        this.width = 100;
        this.height = 10;
        this.speed = 5;
    }

    /**
     * Moves the paddle horizontally.
     * This method updates the paddle's x-coordinate based on its speed.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll leave it as a placeholder
    }

    /**
     * Sets the position of the paddle.
     *
     * @param x the new x-coordinate of the paddle
     * @param y the new y-coordinate of the paddle
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate of the paddle
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the paddle.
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