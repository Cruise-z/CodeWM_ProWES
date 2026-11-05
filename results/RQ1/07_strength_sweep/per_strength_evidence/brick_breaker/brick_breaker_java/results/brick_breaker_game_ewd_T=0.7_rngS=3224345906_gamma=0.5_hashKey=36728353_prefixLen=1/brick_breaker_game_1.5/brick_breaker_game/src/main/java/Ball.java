/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Radius of the ball */
    private int radius;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;

    /**
     * Constructor to initialize the ball with given parameters.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param radius radius of the ball
     * @param dx     initial horizontal velocity
     * @param dy     initial vertical velocity
     */
    public Ball(int x, int y, int radius, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Move the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Bounce the ball off a surface by reversing its velocity.
     * 
     * @param horizontal whether to reverse horizontal velocity
     * @param vertical whether to reverse vertical velocity
     */
    public void bounce(boolean horizontal, boolean vertical) {
        if (horizontal) {
            dx = -dx;
        }
        if (vertical) {
            dy = -dy;
        }
    }

    /**
     * Check if the ball collides with another object.
     * 
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Simple rectangle collision detection
            return x + radius > brick.getX() && 
                   x - radius < brick.getX() + brick.getWidth() &&
                   y + radius > brick.getY() && 
                   y - radius < brick.getY() + brick.getHeight();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Simple rectangle collision detection
            return x + radius > paddle.getX() && 
                   x - radius < paddle.getX() + paddle.getWidth() &&
                   y + radius > paddle.getY() && 
                   y - radius < paddle.getY() + paddle.getHeight();
        }
        return false;
    }

    /**
     * Get the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Get the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Get the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Get the horizontal velocity of the ball.
     *
     * @return horizontal velocity
     */
    public double getDx() {
        return dx;
    }

    /**
     * Get the vertical velocity of the ball.
     *
     * @return vertical velocity
     */
    public double getDy() {
        return dy;
    }

    /**
     * Set the horizontal velocity of the ball.
     *
     * @param dx new horizontal velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }

    /**
     * Set the vertical velocity of the ball.
     *
     * @param dy new vertical velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
    }
}