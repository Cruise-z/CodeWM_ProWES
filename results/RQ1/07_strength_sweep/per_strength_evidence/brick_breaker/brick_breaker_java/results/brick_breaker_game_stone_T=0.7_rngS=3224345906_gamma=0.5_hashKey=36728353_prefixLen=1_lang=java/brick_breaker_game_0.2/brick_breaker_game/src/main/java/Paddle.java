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
    
    /** Speed of the paddle movement */
    private int speed;
    
    /** Left boundary of the game window */
    private static final int LEFT_BOUNDARY = 0;
    
    /** Right boundary of the game window */
    private static final int RIGHT_BOUNDARY = 800; // Assuming window width is 800
    
    /**
     * Constructor for the Paddle class.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param width  width of the paddle
     * @param height height of the paddle
     * @param speed  speed of the paddle movement
     */
    public Paddle(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        if (x > LEFT_BOUNDARY) {
            x -= speed;
        }
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        if (x + width < RIGHT_BOUNDARY) {
            x += speed;
        }
    }
    
    /**
     * Moves the paddle based on input.
     * This method should be called in the game loop.
     */
    public void move() {
        // This method can be extended to handle keyboard input
        // For now, it does nothing as movement is handled by other methods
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
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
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
     * Gets the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
}