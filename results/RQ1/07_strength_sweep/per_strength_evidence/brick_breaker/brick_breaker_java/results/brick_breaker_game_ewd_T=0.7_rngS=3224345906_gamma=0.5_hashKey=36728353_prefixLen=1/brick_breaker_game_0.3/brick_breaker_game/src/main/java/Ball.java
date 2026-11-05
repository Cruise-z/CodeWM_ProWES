/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Width of the ball */
    private int width;
    
    /** Height of the ball */
    private int height;
    
    /** Horizontal speed of the ball */
    private int speedX;
    
    /** Vertical speed of the ball */
    private int speedY;
    
    /** Default x position of the ball */
    private static final int DEFAULT_X = 400;
    
    /** Default y position of the ball */
    private static final int DEFAULT_Y = 300;
    
    /** Default width of the ball */
    private static final int DEFAULT_WIDTH = 10;
    
    /** Default height of the ball */
    private static final int DEFAULT_HEIGHT = 10;
    
    /** Default horizontal speed of the ball */
    private static final int DEFAULT_SPEED_X = 2;
    
    /** Default vertical speed of the ball */
    private static final int DEFAULT_SPEED_Y = 2;
    
    /**
     * Constructor for Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.speedX = DEFAULT_SPEED_X;
        this.speedY = DEFAULT_SPEED_Y;
    }
    
    /**
     * Moves the ball according to its current speed.
     * Updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }
    
    /**
     * Bounces the ball off a surface.
     * Reverses the specified direction's speed.
     * @param direction the direction to bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            this.speedX = -this.speedX;
        } else if ("vertical".equals(direction)) {
            this.speedY = -this.speedY;
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x < paddle.getX() + paddle.getWidth() &&
                   this.x + this.width > paddle.getX() &&
                   this.y < paddle.getY() + paddle.getHeight() &&
                   this.y + this.height > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x < brick.getX() + brick.getWidth() &&
                   this.x + this.width > brick.getX() &&
                   this.y < brick.getY() + brick.getHeight() &&
                   this.y + this.height > brick.getY();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the ball.
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the ball.
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}