/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Diameter of the ball. */
    private static final int BALL_SIZE = 20;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Speed at which the ball moves. */
    private static final double BALL_SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with a default velocity.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = BALL_SPEED;
        this.dy = -BALL_SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's x and y coordinates.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * Reverses the appropriate velocity component based on the bounce direction.
     *
     * @param direction the direction of the bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            dx = -dx;
        } else if ("y".equals(direction)) {
            dy = -dy;
        }
    }
    
    /**
     * Resets the ball to the specified position.
     * Resets the ball's velocity to the default values.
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
     * Checks if the ball intersects with another object.
     * Uses a simple bounding box intersection check.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + BALL_SIZE > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + BALL_SIZE > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + BALL_SIZE > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + BALL_SIZE > brick.getY();
        }
        return false;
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
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return BALL_SIZE;
    }
}