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
     * Moves the paddle.
     * This method should be called every frame to update the paddle's position.
     */
    public void move() {
        // In a full implementation, this would handle input from the user
        // For now, we'll keep the paddle stationary
        // In a real game, this might be:
        // if (leftPressed) {
        //     x -= speed;
        // }
        // if (rightPressed) {
        //     x += speed;
        // }
        // Keep paddle within boundaries
        // x = Math.max(LEFT_BOUNDARY, Math.min(RIGHT_BOUNDARY - width, x));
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