/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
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
    
    /** Minimum X position (left boundary) */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right boundary) */
    private static final int MAX_X = 800 - 100; // Assuming window width is 800 and paddle width is 100
    
    /**
     * Constructor to initialize the paddle with given position and dimensions.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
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
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Paddle(int x, int y) {
        this(x, y, 100, 10); // Default width and height
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle based on keyboard input.
     * In a real implementation, this would be called based on key events.
     */
    public void move() {
        // Placeholder for input handling
        // In a real game, this would respond to keyboard input
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Sets the X coordinate of the paddle.
     *
     * @param x new X coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the Y coordinate of the paddle.
     *
     * @param y new Y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Sets the width of the paddle.
     *
     * @param width new width
     */
    public void setWidth(int width) {
        this.width = width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Sets the height of the paddle.
     *
     * @param height new height
     */
    public void setHeight(int height) {
        this.height = height;
    }
}