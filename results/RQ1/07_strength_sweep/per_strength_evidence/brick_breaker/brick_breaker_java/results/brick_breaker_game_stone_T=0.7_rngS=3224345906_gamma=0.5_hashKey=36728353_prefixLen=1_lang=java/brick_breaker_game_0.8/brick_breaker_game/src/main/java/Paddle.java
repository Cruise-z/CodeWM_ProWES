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
    
    /**
     * Constructor for the Paddle class.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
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
     * Ensures the paddle doesn't move outside the left boundary of the window.
     */
    public void moveLeft() {
        this.x -= this.speed;
        if (this.x < 0) {
            this.x = 0;
        }
    }
    
    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the right boundary of the window.
     */
    public void moveRight() {
        this.x += this.speed;
        if (this.x + this.width > 800) { // Assuming window width is 800
            this.x = 800 - this.width;
        }
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate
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