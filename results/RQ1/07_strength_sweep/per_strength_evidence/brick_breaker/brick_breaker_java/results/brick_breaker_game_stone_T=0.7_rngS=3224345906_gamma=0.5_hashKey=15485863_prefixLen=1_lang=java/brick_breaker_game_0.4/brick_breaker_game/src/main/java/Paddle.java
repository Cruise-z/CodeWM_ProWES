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
    private final int width = 100;
    
    /** The height of the paddle. */
    private final int height = 10;
    
    /** The speed at which the paddle moves. */
    private final int speed = 5;

    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle with default position.
     */
    public Paddle() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Sets the position of the paddle.
     *
     * @param x the x-coordinate of the paddle's position
     * @param y the y-coordinate of the paddle's position
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the paddle's position.
     *
     * @return the x-coordinate of the paddle's position
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the paddle's position.
     *
     * @return the y-coordinate of the paddle's position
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
        return width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public int getHeight() {
        return height;
    }

    /**
     * Moves the paddle to the left.
     * This method updates the paddle's x-coordinate to move it leftward,
     * ensuring it doesn't move outside the game boundaries.
     */
    public void moveLeft() {
        // Ensure paddle doesn't move off the left side of the screen
        if (x > 0) {
            x -= speed;
        }
    }

    /**
     * Moves the paddle to the right.
     * This method updates the paddle's x-coordinate to move it rightward,
     * ensuring it doesn't move outside the game boundaries.
     */
    public void moveRight() {
        // Ensure paddle doesn't move off the right side of the screen
        if (x < 800 - width) {
            x += speed;
        }
    }

    /**
     * Moves the paddle based on input.
     * This method serves as an interface for external input handling.
     * It can be called with a boolean parameter indicating direction:
     * true for right, false for left.
     *
     * @param isMovingRight true if moving right, false if moving left
     */
    public void move(boolean isMovingRight) {
        if (isMovingRight) {
            moveRight();
        } else {
            moveLeft();
        }
    }
}