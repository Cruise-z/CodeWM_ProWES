/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity in the x direction. */
    private double velocityX;
    
    /** Velocity in the y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Speed multiplier for the ball. */
    private static final double SPEED_MULTIPLIER = 3.0;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x initial x position of the ball
     * @param y initial y position of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED_MULTIPLIER;
        this.velocityY = -SPEED_MULTIPLIER;
    }
    
    /**
     * Moves the ball according to its velocity.
     * Updates the ball's x and y positions.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing its y velocity.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing its x velocity.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Sets the horizontal direction of the ball.
     * This affects the x velocity based on the given value.
     *
     * @param direction the horizontal direction (-0.5 to 0.5)
     */
    public void setDirection(double direction) {
        this.velocityX = direction * SPEED_MULTIPLIER;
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
            return (this.x + RADIUS > paddle.getX() && 
                    this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                    this.y + RADIUS > paddle.getY() && 
                    this.y - RADIUS < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + RADIUS > brick.getX() && 
                    this.x - RADIUS < brick.getX() + brick.getWidth() &&
                    this.y + RADIUS > brick.getY() && 
                    this.y - RADIUS < brick.getY() + brick.getHeight());
        }
        return false;
    }
    
    /**
     * Gets the current x position of the ball.
     *
     * @return the x position
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the ball.
     *
     * @return the y position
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
        return RADIUS;
    }
}