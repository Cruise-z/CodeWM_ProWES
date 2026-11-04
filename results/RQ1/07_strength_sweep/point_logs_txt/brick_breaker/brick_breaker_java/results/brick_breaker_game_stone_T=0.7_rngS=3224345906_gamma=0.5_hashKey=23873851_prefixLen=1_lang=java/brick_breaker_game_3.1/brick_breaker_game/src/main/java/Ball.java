/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final int INITIAL_BALL_SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off a surface.
     *
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            this.dx = -this.dx;
        } else if ("y".equals(direction)) {
            this.dy = -this.dy;
        }
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x x coordinate to reset to
     * @param y y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = INITIAL_BALL_SPEED;
        this.dy = -INITIAL_BALL_SPEED;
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
            return this.x + BALL_RADIUS > paddle.getX() && 
                   this.x - BALL_RADIUS < paddle.getX() + paddle.getWidth() &&
                   this.y + BALL_RADIUS > paddle.getY() && 
                   this.y - BALL_RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x + BALL_RADIUS > brick.getX() && 
                   this.x - BALL_RADIUS < brick.getX() + brick.getWidth() &&
                   this.y + BALL_RADIUS > brick.getY() && 
                   this.y - BALL_RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius of the ball
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}