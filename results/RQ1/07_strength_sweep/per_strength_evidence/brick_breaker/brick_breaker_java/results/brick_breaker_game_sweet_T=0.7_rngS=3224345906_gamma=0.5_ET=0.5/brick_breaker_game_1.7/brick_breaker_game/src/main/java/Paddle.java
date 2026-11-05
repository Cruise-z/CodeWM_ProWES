/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private int width;
    
    /** Height of the paddle */
    private int height;
    
    /** Speed of the paddle movement */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructor to initialize the paddle with given parameters.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param width  width of the paddle
     * @param height height of the paddle
     */
    public Paddle(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Move the paddle to the left.
     * The paddle will not move beyond the left edge of the game area.
     */
    public void moveLeft() {
        this.x = Math.max(0, this.x - PADDLE_SPEED);
    }
    
    /**
     * Move the paddle to the right.
     * The paddle will not move beyond the right edge of the game area.
     */
    public void moveRight() {
        // Assuming game width is 800, but we'll use a more flexible approach
        // by getting the maximum x position based on game width
        this.x = Math.min(800 - this.width, this.x + PADDLE_SPEED);
    }
    
    /**
     * Get the current X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Get the current Y coordinate of the paddle.
     *
     * @return Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Get the width of the paddle.
     *
     * @return width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Get the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return this.height;
    }
}