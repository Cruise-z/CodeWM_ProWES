/**
 * Paddle class represents the paddle controlled by the player in the Brick Breaker game.
 * It handles the movement of the paddle based on player input.
 */
public class Paddle {
    /** The x-coordinate of the paddle's top-left corner. */
    private int x;
    
    /** The y-coordinate of the paddle's top-left corner. */
    private int y;
    
    /** The width of the paddle. */
    private int width;
    
    /** The height of the paddle. */
    private int height;
    
    /** The speed at which the paddle moves. */
    private static final int MOVE_SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     *
     * @param x      the initial x-coordinate of the paddle
     * @param y      the initial y-coordinate of the paddle
     * @param width  the width of the paddle
     * @param height the height of the paddle
     */
    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle horizontally.
     * This method would typically be called in response to player input,
     * but for this implementation, it just moves the paddle by a fixed amount.
     */
    public void move() {
        // In a full implementation, this would respond to keyboard input
        // For now, we'll simulate movement by moving the paddle left or right
        // by a fixed amount (this could be changed based on input)
        x += MOVE_SPEED;
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public int getY() {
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