/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement, bouncing, and collision detection of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Speed of the ball. */
    private static final double BALL_SPEED = 3.0;

    /**
     * Constructor initializes the ball at the specified position with default speed.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed; // Start moving upwards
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
     * Checks if the ball intersects with another object (e.g., paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + BALL_RADIUS > paddle.getX() && 
                   x - BALL_RADIUS < paddle.getX() + paddle.getWidth() &&
                   y + BALL_RADIUS > paddle.getY() && 
                   y - BALL_RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + BALL_RADIUS > brick.getX() && 
                   x - BALL_RADIUS < brick.getX() + brick.getWidth() &&
                   y + BALL_RADIUS > brick.getY() && 
                   y - BALL_RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }

    /**
     * Resets the ball to the specified position.
     *
     * @param x the x-coordinate to reset to
     * @param y the y-coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = BALL_SPEED;
        this.dy = -BALL_SPEED;
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public double getDX() {
        return dx;
    }

    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public double getDY() {
        return dy;
    }

    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx the new horizontal velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }

    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy the new vertical velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}