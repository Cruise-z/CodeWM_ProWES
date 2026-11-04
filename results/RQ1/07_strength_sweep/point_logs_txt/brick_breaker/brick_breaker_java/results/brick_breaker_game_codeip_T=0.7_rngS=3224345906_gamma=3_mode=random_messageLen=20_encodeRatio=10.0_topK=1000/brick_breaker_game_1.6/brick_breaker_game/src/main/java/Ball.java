/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Size of the ball */
    private int size;
    
    /** Horizontal velocity of the ball */
    private int dx;
    
    /** Vertical velocity of the ball */
    private int dy;
    
    /** Speed of the ball movement */
    private int speed;

    /**
     * Constructor to initialize the ball with default values.
     */
    public Ball() {
        this.x = 400; // Default x position
        this.y = 300; // Default y position
        this.size = 10; // Default size
        this.dx = 2; // Default horizontal velocity
        this.dy = -2; // Default vertical velocity
        this.speed = 2; // Default speed
    }

    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Bounces the ball horizontally.
     */
    public void bounceX() {
        dx = -dx;
    }

    /**
     * Bounces the ball vertically.
     */
    public void bounceY() {
        dy = -dy;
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