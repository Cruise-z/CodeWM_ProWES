/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement logic.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double x;
    
    /** The y-coordinate of the paddle's position. */
    private double y;
    
    /** The width of the paddle. */
    private static final int WIDTH = 100;
    
    /** The height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** The speed at which the paddle moves. */
    private static final int SPEED = 5;

    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle at the default position.
     */
    public Paddle() {
        this.x = 350.0; // Default x position
        this.y = 550.0; // Default y position
    }

    /**
     * Moves the paddle horizontally based on its current position.
     * This method updates the paddle's x-coordinate.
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
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate of the paddle
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate of the paddle
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}