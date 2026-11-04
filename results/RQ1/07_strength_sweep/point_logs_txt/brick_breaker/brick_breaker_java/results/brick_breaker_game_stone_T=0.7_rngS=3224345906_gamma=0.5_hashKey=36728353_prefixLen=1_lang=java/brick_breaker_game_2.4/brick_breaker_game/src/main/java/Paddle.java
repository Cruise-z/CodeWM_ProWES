/**
 * Paddle class represents the paddle that the player controls.
 * This class handles the paddle's movement and position.
 */
public class Paddle {
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** X coordinate of the paddle's position. */
    private int x;
    
    /** Y coordinate of the paddle's position. */
    private int y;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle with the specified dimensions and position.
     *
     * @param width  the width of the paddle
     * @param height the height of the paddle
     * @param x      the initial x coordinate of the paddle
     * @param y      the initial y coordinate of the paddle
     */
    public Paddle(int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the left edge of the window.
     */
    public void moveLeft() {
        this.x -= PADDLE_SPEED;
        if (this.x < 0) {
            this.x = 0;
        }
    }
    
    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the right edge of the window.
     */
    public void moveRight() {
        this.x += PADDLE_SPEED;
        if (this.x > 800 - this.width) { // Assuming window width is 800
            this.x = 800 - this.width;
        }
    }
    
    /**
     * Moves the paddle based on keyboard input.
     * This is a placeholder method that can be extended to handle actual input.
     */
    public void move() {
        // In a real implementation, this method would respond to keyboard input
        // For now, it does nothing as the movement is handled elsewhere
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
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