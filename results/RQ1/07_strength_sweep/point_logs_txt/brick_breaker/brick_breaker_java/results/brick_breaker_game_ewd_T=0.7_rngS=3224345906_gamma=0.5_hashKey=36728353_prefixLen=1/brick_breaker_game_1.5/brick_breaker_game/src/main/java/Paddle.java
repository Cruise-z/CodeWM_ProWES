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
    private static final int PADDLE_SPEED = 5;

    /**
     * Constructor to initialize the paddle with given parameters.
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
     * Move the paddle.
     * In a real implementation, this would respond to user input.
     * For this basic implementation, it moves the paddle horizontally.
     */
    public void move() {
        // Simple horizontal movement - in a real game this would be controlled by input
        x += PADDLE_SPEED;
        
        // Bounce off right wall
        if (x + width > 800) {
            x = 800 - width;
        }
    }

    /**
     * Get the x coordinate of the paddle.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Get the y coordinate of the paddle.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Get the width of the paddle.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Get the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
}