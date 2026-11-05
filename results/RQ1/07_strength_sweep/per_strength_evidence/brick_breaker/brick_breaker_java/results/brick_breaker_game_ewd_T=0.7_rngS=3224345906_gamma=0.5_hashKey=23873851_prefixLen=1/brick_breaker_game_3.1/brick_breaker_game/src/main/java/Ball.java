/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 * The ball moves according to its velocity and can bounce off walls, paddle, and bricks.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X component of the ball's velocity. */
    private double velocityX;
    
    /** Y component of the ball's velocity. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize velocity with random direction (for simplicity, using fixed direction)
        this.velocityX = speed;
        this.velocityY = -speed;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
     * @param axis the axis to bounce off ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            this.velocityX = -this.velocityX;
        } else if ("y".equals(axis)) {
            this.velocityY = -this.velocityY;
        }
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
            return (this.x + BALL_RADIUS >= paddle.getX() && 
                   this.x - BALL_RADIUS <= paddle.getX() + paddle.getWidth() &&
                   this.y + BALL_RADIUS >= paddle.getY() && 
                   this.y - BALL_RADIUS <= paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + BALL_RADIUS >= brick.getX() && 
                   this.x - BALL_RADIUS <= brick.getX() + brick.getWidth() &&
                   this.y + BALL_RADIUS >= brick.getY() && 
                   this.y - BALL_RADIUS <= brick.getY() + brick.getHeight());
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     * 
     * @return x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * 
     * @return y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     * 
     * @return ball radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}