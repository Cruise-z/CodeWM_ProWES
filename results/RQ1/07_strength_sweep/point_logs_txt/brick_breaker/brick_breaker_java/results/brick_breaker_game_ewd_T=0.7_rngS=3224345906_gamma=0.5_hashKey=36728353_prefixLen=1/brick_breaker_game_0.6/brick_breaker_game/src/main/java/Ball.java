/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Size of the ball */
    private int size;
    
    /** Horizontal velocity of the ball */
    private int velocityX;
    
    /** Vertical velocity of the ball */
    private int velocityY;
    
    /** Default x position */
    private static final int DEFAULT_X = 400;
    
    /** Default y position */
    private static final int DEFAULT_Y = 300;
    
    /** Default size */
    private static final int DEFAULT_SIZE = 10;
    
    /** Default horizontal velocity */
    private static final int DEFAULT_VELOCITY_X = 2;
    
    /** Default vertical velocity */
    private static final int DEFAULT_VELOCITY_Y = 2;
    
    /** Screen width boundary */
    private static final int SCREEN_WIDTH = 800;
    
    /** Screen height boundary */
    private static final int SCREEN_HEIGHT = 600;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.size = DEFAULT_SIZE;
        this.velocityX = DEFAULT_VELOCITY_X;
        this.velocityY = DEFAULT_VELOCITY_Y;
    }
    
    /**
     * Moves the ball based on its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Bounces the ball horizontally.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Bounces the ball vertically.
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * @param other The object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + size > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + size > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + size > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + size > brick.getY();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     * @return size
     */
    public int getSize() {
        return size;
    }
}