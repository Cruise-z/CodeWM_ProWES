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
     */
    public void moveLeft() {
        this.x -= PADDLE_SPEED;
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x += PADDLE_SPEED;
    }
    
    /**
     * Updates the paddle position.
     * In a real implementation, this might handle input or AI movement.
     */
    public void move() {
        // For now, we just keep the current position
        // In a full implementation, this would respond to input events
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Sets the x coordinate of the paddle.
     *
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the y coordinate of the paddle.
     *
     * @param y new y coordinate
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