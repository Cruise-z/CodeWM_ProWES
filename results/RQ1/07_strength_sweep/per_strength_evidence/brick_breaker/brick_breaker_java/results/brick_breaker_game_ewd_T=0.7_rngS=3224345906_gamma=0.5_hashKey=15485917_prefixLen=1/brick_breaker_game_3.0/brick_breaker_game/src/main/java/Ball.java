/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and bouncing mechanics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private int x;
    
    /** Y coordinate of the ball's center. */
    private int y;
    
    /** Size of the ball (diameter). */
    private int size;
    
    /** Horizontal velocity of the ball. */
    private int dx;
    
    /** Vertical velocity of the ball. */
    private int dy;
    
    /** Default size of the ball. */
    private static final int DEFAULT_SIZE = 10;
    
    /** Default horizontal speed of the ball. */
    private static final int DEFAULT_DX = 5;
    
    /** Default vertical speed of the ball. */
    private static final int DEFAULT_DY = 5;
    
    /**
     * Constructor initializes the ball with given position and velocity.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     * @param dx initial horizontal velocity
     * @param dy initial vertical velocity
     */
    public Ball(int x, int y, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.size = DEFAULT_SIZE;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     */
    public void bounce() {
        dy = -dy;
    }
    
    /**
     * Gets the X coordinate of the ball's center.
     *
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball's center.
     *
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return size
     */
    public int getSize() {
        return size;
    }
    
    /**
     * Sets the X coordinate of the ball's center.
     *
     * @param x new X coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Sets the Y coordinate of the ball's center.
     *
     * @param y new Y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * This is a simplified intersection check.
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + size > brick.getX() &&
                   x < brick.getX() + brick.getWidth() &&
                   y + size > brick.getY() &&
                   y < brick.getY() + brick.getHeight();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + size > paddle.getX() &&
                   x < paddle.getX() + paddle.getWidth() &&
                   y + size > paddle.getY() &&
                   y < paddle.getY() + paddle.getHeight();
        }
        return false;
    }
}