/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Diameter of the ball */
    private static final int SIZE = 20;
    
    /** Horizontal speed of the ball */
    private int dx;
    
    /** Vertical speed of the ball */
    private int dy;
    
    /** Default speed of the ball */
    private static final int DEFAULT_SPEED = 3;

    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
    }

    /**
     * Moves the ball by updating its position based on velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Makes the ball bounce by reversing its vertical velocity.
     */
    public void bounce() {
        dy = -dy;
    }

    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + SIZE > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + SIZE > brick.getY();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + SIZE > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + SIZE > paddle.getY();
        }
        return false;
    }

    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public int getDX() {
        return dx;
    }

    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public int getDY() {
        return dy;
    }

    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx the new horizontal velocity
     */
    public void setDX(int dx) {
        this.dx = dx;
    }

    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy the new vertical velocity
     */
    public void setDY(int dy) {
        this.dy = dy;
    }
}