/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;

    /**
     * Constructor initializes the paddle with given position and dimensions.
     *
     * @param x      X coordinate of the paddle's top-left corner
     * @param y      Y coordinate of the paddle's top-left corner
     * @param width  Width of the paddle
     * @param height Height of the paddle
     */
    public Paddle(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Moves the paddle horizontally based on its current position.
     * This is a simplified implementation that assumes movement is handled
     * externally (e.g., through input handlers). In a full implementation,
     * this would likely take input parameters or be driven by an input handler.
     */
    public void move() {
        // In a more complete implementation, this would respond to input
        // For now, we just keep the paddle stationary
        // In a real game, this would be updated based on keyboard input
    }

    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate of the paddle
     */
    public double getX() {
        return x;
    }

    /**
     * Sets the X coordinate of the paddle.
     *
     * @param x New X coordinate
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate of the paddle
     */
    public double getY() {
        return y;
    }

    /**
     * Sets the Y coordinate of the paddle.
     *
     * @param y New Y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return Width of the paddle
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public int getHeight() {
        return height;
    }
}