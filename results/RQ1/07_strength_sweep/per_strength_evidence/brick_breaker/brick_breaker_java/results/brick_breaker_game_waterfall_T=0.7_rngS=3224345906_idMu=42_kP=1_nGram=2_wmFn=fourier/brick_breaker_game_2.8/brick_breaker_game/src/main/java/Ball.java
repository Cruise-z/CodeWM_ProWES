/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Velocity of the ball in the X direction. */
    private double velocityX;
    
    /** Velocity of the ball in the Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 2.0;
    
    /**
     * Constructor initializes the ball at the specified position with default speed.
     *
     * @param x the initial X coordinate of the ball
     * @param y the initial Y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = speed;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
     * @param horizontal true if the bounce is horizontal, false if vertical
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            velocityX = -velocityX;
        } else {
            velocityY = -velocityY;
        }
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
     * @param x the X coordinate to reset to
     * @param y the Y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = DEFAULT_SPEED;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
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