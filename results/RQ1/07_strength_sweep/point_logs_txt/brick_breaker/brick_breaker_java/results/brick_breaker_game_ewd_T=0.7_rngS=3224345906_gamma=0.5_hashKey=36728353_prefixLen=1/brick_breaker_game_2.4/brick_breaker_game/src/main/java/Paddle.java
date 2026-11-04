/**
 * Paddle class represents the paddle that the player controls.
 * The paddle moves horizontally at the bottom of the screen.
 */
public class Paddle {
    
    /** Width of the paddle. */
    private final int width;
    
    /** Height of the paddle. */
    private final int height;
    
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private final int y;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 8;
    
    /**
     * Constructs a new Paddle with the specified dimensions and position.
     *
     * @param width width of the paddle
     * @param height height of the paddle
     * @param x initial x position of the paddle
     * @param y initial y position of the paddle
     */
    public Paddle(int width, int height, double x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     * The paddle cannot move outside the left edge of the window.
     */
    public void moveLeft() {
        x -= PADDLE_SPEED;
        if (x < 0) {
            x = 0;
        }
    }
    
    /**
     * Moves the paddle to the right.
     * The paddle cannot move outside the right edge of the window.
     */
    public void moveRight() {
        x += PADDLE_SPEED;
        // Assuming WINDOW_WIDTH is accessible, but since it's not defined here,
        // we'll use a reasonable default or constant
        final int WINDOW_WIDTH = 800; // Same as in Game.java
        if (x > WINDOW_WIDTH - width) {
            x = WINDOW_WIDTH - width;
        }
    }
    
    /**
     * Moves the paddle based on input (placeholder for input handling).
     * In a real implementation, this would respond to keyboard input.
     */
    public void move() {
        // Placeholder for input handling
        // This method could be expanded to accept input parameters
        // or be called by an input handler
    }
    
    /**
     * Gets the current x coordinate of the paddle.
     *
     * @return x coordinate of the paddle
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the paddle.
     *
     * @return y coordinate of the paddle
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width of the paddle
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height of the paddle
     */
    public int getHeight() {
        return height;
    }
}