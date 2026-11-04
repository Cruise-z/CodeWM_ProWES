/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 2.0;
    
    /**
     * Constructor to initialize the ball at the specified position with default speed.
     *
     * @param x the x coordinate of the ball's center
     * @param y the y coordinate of the ball's center
     */
    public Ball(double x, double y) {
        this(x, y, DEFAULT_SPEED);
    }
    
    /**
     * Constructor to initialize the ball at the specified position with specified speed.
     *
     * @param x the x coordinate of the ball's center
     * @param y the y coordinate of the ball's center
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction but with the specified speed
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
     * @param axis the axis along which to bounce ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            dx = -dx;
        } else if ("y".equals(axis)) {
            dy = -dy;
        }
    }
    
    /**
     * Resets the ball to the specified position.
     * 
     * @param x the new x coordinate of the ball's center
     * @param y the new y coordinate of the ball's center
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity with a random direction but same speed
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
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
            return (x + BALL_RADIUS > paddle.getX() && 
                    x - BALL_RADIUS < paddle.getX() + paddle.getWidth() &&
                    y + BALL_RADIUS > paddle.getY() && 
                    y - BALL_RADIUS < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (x + BALL_RADIUS > brick.getX() && 
                    x - BALL_RADIUS < brick.getX() + brick.getWidth() &&
                    y + BALL_RADIUS > brick.getY() && 
                    y - BALL_RADIUS < brick.getY() + brick.getHeight());
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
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
        return BALL_RADIUS;
    }
}