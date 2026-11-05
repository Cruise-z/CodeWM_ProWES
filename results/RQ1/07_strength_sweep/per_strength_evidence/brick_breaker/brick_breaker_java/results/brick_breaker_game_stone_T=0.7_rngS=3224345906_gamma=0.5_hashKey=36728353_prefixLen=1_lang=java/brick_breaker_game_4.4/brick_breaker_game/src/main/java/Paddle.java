/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private int width;
    
    /** Height of the paddle */
    private int height;
    
    /** Speed at which the paddle moves */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructor to initialize the paddle with given position and dimensions.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param width  width of the paddle
     * @param height height of the paddle
     */
    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Constructor to initialize the paddle with default dimensions.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Paddle(int x, int y) {
        this(x, y, 100, 10);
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
        if (this.x > 800 - this.width) {
            this.x = 800 - this.width;
        }
    }
    
    /**
     * Moves the paddle based on input.
     * In a real implementation, this would be triggered by keyboard input.
     */
    public void move() {
        // Placeholder for movement logic
        // In a real game, this would respond to keyboard events
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return this.height;
    }
}