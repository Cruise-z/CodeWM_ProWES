/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    
    /** Radius of the ball. */
    private final int radius;
    
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Speed of the ball. */
    private static final double BALL_SPEED = 3.0;
    
    /** Initial x velocity of the ball. */
    private static final double BALL_INITIAL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball. */
    private static final double BALL_INITIAL_DY = -BALL_SPEED;
    
    /**
     * Constructs a new Ball with specified properties.
     *
     * @param radius the radius of the ball
     * @param x      the initial x coordinate of the ball
     * @param y      the initial y coordinate of the ball
     * @param dx     the initial x velocity of the ball
     * @param dy     the initial y velocity of the ball
     */
    public Ball(int radius, double x, double y, double dx, double dy) {
        this.radius = radius;
        this.x = x;
        this.y = y;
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
     * Makes the ball bounce off a horizontal surface by reversing its y velocity.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Makes the ball bounce off a vertical surface by reversing its x velocity.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Sets the direction of the ball based on an angle.
     *
     * @param angle the angle in radians
     */
    public void setDirection(double angle) {
        dx = BALL_SPEED * Math.cos(angle);
        dy = BALL_SPEED * Math.sin(angle);
    }
    
    /**
     * Resets the ball to its starting position.
     */
    public void resetPosition() {
        x = 400; // Assuming window width is 800
        y = 300; // Assuming window height is 600
        dx = BALL_INITIAL_DX;
        dy = BALL_INITIAL_DY;
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + radius > paddle.getX() && 
                   x - radius < paddle.getX() + paddle.getWidth() &&
                   y + radius > paddle.getY() && 
                   y - radius < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + radius > brick.getX() && 
                   x - radius < brick.getX() + brick.getWidth() &&
                   y + radius > brick.getY() && 
                   y - radius < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the current x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return radius;
    }
}