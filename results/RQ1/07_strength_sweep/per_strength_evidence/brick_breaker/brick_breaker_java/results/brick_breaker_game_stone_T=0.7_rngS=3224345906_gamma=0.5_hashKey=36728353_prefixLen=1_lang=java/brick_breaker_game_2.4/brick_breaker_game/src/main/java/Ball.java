/**
 * Ball class represents the ball that bounces around the screen.
 * This class handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    
    /** Radius of the ball. */
    private int radius;
    
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Initial x position of the ball. */
    private static final int BALL_START_X = 400;
    
    /** Initial y position of the ball. */
    private static final int BALL_START_Y = 300;
    
    /** Initial x velocity of the ball. */
    private static final double BALL_INITIAL_DX = 3.0;
    
    /** Initial y velocity of the ball. */
    private static final double BALL_INITIAL_DY = -3.0;
    
    /**
     * Constructs a new Ball with the specified parameters.
     *
     * @param radius the radius of the ball
     * @param x      the initial x coordinate of the ball
     * @param y      the initial y coordinate of the ball
     * @param dx     the initial x velocity of the ball
     * @param dy     the initial y velocity of the ball
     */
    public Ball(int radius, int x, int y, double dx, double dy) {
        this.radius = radius;
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the ball's horizontal velocity direction.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Resets the ball to its initial position and velocity.
     */
    public void resetPosition() {
        this.x = BALL_START_X;
        this.y = BALL_START_Y;
        this.dx = BALL_INITIAL_DX;
        this.dy = BALL_INITIAL_DY;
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
            return this.x + this.radius > paddle.getX() &&
                   this.x - this.radius < paddle.getX() + paddle.getWidth() &&
                   this.y + this.radius > paddle.getY() &&
                   this.y - this.radius < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x + this.radius > brick.getX() &&
                   this.x - this.radius < brick.getX() + brick.getWidth() &&
                   this.y + this.radius > brick.getY() &&
                   this.y - this.radius < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return this.radius;
    }
}