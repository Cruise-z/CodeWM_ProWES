/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle within the game window.
 */
public class Paddle {
    
    /** X coordinate of the paddle. */
    private double x;
    
    /** Y coordinate of the paddle. */
    private double y;
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle with the specified position and dimensions.
     *
     * @param x      the x coordinate of the paddle
     * @param y      the y coordinate of the paddle
     * @param width  the width of the paddle
     * @param height the height of the paddle
     */
    public Paddle(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the left boundary of the window.
     */
    public void moveLeft() {
        this.x -= PADDLE_SPEED;
        if (this.x < 0) {
            this.x = 0;
        }
    }
    
    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the right boundary of the window.
     */
    public void moveRight() {
        this.x += PADDLE_SPEED;
        if (this.x + this.width > 800) { // Assuming window width is 800
            this.x = 800 - this.width;
        }
    }
    
    /**
     * Moves the paddle based on input.
     * This method is called by the Game class to update paddle position.
     */
    public void move() {
        // In a real implementation, this would check for input keys
        // For now, we'll leave it empty as the movement is handled elsewhere
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}