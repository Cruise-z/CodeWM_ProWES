/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private double width;
    
    /** Height of the paddle. */
    private double height;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 8.0;
    
    /** The left boundary of the game area. */
    private static final int GAME_LEFT_BOUNDARY = 0;
    
    /** The right boundary of the game area. */
    private static final int GAME_RIGHT_BOUNDARY = 800; // Assuming GAME_WIDTH is 800
    
    /**
     * Constructor initializes the paddle with given position and dimensions.
     *
     * @param x      X coordinate of the paddle's top-left corner
     * @param y      Y coordinate of the paddle's top-left corner
     * @param width  Width of the paddle
     * @param height Height of the paddle
     */
    public Paddle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle left.
     * Ensures the paddle doesn't move outside the left boundary.
     */
    public void moveLeft() {
        if (x > GAME_LEFT_BOUNDARY) {
            x -= PADDLE_SPEED;
        }
    }
    
    /**
     * Moves the paddle right.
     * Ensures the paddle doesn't move outside the right boundary.
     */
    public void moveRight() {
        if (x + width < GAME_RIGHT_BOUNDARY) {
            x += PADDLE_SPEED;
        }
    }
    
    /**
     * Moves the paddle based on user input.
     * This method is called from the Game class during each update cycle.
     */
    public void move() {
        // In a full implementation, this would handle keyboard input
        // For now, we assume the paddle moves based on some external control
        // This method can be expanded later to include keyboard input handling
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public double getHeight() {
        return height;
    }
}