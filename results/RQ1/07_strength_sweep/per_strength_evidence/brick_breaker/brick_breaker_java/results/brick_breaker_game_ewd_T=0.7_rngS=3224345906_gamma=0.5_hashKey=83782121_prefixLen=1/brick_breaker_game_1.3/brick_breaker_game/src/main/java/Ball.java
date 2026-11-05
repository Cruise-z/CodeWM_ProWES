/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Speed of the ball in the x direction. */
    private double speedX;
    
    /** Speed of the ball in the y direction. */
    private double speedY;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the x coordinate of the ball's center
     * @param y the y coordinate of the ball's center
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.speedX = DEFAULT_SPEED;
        this.speedY = -DEFAULT_SPEED;
    }

    /**
     * Moves the ball based on its current speed.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }

    /**
     * Bounces the ball off a surface.
     * 
     * @param axis the axis along which to bounce ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            speedX = -speedX;
        } else if ("y".equals(axis)) {
            speedY = -speedY;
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
     * @param x the new x coordinate of the ball's center
     * @param y the new y coordinate of the ball's center
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.speedX = DEFAULT_SPEED;
        this.speedY = -DEFAULT_SPEED;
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