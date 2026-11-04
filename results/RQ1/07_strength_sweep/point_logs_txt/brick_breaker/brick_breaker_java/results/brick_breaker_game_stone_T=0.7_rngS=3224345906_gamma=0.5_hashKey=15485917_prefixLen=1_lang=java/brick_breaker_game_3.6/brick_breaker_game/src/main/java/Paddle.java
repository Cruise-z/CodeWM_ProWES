/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 15;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;

    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x the initial x-coordinate of the paddle
     * @param y the initial y-coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle left.
     * This method updates the paddle's x-coordinate to move it leftward,
     * ensuring it doesn't go beyond the left edge of the window.
     */
    public void moveLeft() {
        this.x -= SPEED;
        // Keep paddle within left boundary
        if (this.x < 0) {
            this.x = 0;
        }
    }

    /**
     * Moves the paddle right.
     * This method updates the paddle's x-coordinate to move it rightward,
     * ensuring it doesn't go beyond the right edge of the window.
     */
    public void moveRight() {
        this.x += SPEED;
        // Keep paddle within right boundary
        // Assuming window width is 800 (from Game class)
        if (this.x > 800 - WIDTH) {
            this.x = 800 - WIDTH;
        }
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