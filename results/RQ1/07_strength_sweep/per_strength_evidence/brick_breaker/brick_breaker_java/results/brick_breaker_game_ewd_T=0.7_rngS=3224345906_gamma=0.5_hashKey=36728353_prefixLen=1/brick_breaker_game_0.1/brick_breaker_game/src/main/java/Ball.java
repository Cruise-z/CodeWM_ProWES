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
    
    /** Horizontal velocity of the ball */
    private int dx;
    
    /** Vertical velocity of the ball */
    private int dy;
    
    /** Default x position */
    private static final int DEFAULT_X = 400;
    
    /** Default y position */
    private static final int DEFAULT_Y = 300;
    
    /** Default width */
    private static final int DEFAULT_WIDTH = 10;
    
    /** Default height */
    private static final int DEFAULT_HEIGHT = 10;
    
    /** Default horizontal speed */
    private static final int DEFAULT_DX = 2;
    
    /** Default vertical speed */
    private static final int DEFAULT_DY = -2;
    
    /**
     * Constructor for Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.dx = DEFAULT_DX;
        this.dy = DEFAULT_DY;
    }
    
    /**
     * Moves the ball by updating its position based on velocity.
     * This method updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * @param horizontal true if bouncing off a horizontal surface (left/right wall), 
     *                   false if bouncing off a vertical surface (top/bottom wall or paddle)
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            // Horizontal bounce (left/right wall)
            this.dx = -this.dx;
        } else {
            // Vertical bounce (top wall, bottom wall, or paddle)
            this.dy = -this.dy;
        }
    }
    
    /**
     * Checks if this ball intersects with another object (brick or paddle).
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x < brick.getX() + brick.getWidth() &&
                   this.x + this.width > brick.getX() &&
                   this.y < brick.getY() + brick.getHeight() &&
                   this.y + this.height > brick.getY();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x < paddle.getX() + paddle.getWidth() &&
                   this.x + this.width > paddle.getX() &&
                   this.y < paddle.getY() + paddle.getHeight() &&
                   this.y + this.height > paddle.getY();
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