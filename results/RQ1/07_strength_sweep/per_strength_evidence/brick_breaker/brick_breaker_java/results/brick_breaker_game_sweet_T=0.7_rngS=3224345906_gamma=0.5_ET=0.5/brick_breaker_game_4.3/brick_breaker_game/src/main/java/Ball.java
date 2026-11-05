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
    private int dx;
    
    /** Vertical velocity of the ball */
    private int dy;

    /**
     * Constructor to initialize the ball.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param size   size of the ball
     */
    public Ball(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.dx = 5; // Default horizontal speed
        this.dy = -5; // Default vertical speed (upward)
    }

    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Makes the ball bounce off surfaces.
     * This changes the ball's direction based on the surface it hits.
     */
    public void bounce() {
        // For a basic bounce, we just reverse the relevant velocity component
        // In a more complex implementation, this could be more sophisticated
        dy = -dy;
    }

    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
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
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the x coordinate of the ball.
     *
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the y coordinate of the ball.
     *
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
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
     * Gets the horizontal velocity of the ball.
     *
     * @return horizontal velocity
     */
    public int getDX() {
        return dx;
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
     * Gets the vertical velocity of the ball.
     *
     * @return vertical velocity
     */
    public int getDY() {
        return dy;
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