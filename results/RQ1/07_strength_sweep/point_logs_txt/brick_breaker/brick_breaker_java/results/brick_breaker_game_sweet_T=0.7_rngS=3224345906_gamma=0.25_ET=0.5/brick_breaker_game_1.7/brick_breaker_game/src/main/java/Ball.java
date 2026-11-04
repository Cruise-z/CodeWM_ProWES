/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball */
    private double x;
    
    /** The y-coordinate of the ball */
    private double y;
    
    /** The x velocity of the ball */
    private double velocityX;
    
    /** The y velocity of the ball */
    private double velocityY;
    
    /** The radius of the ball */
    private static final int RADIUS = 10;
    
    /** The default speed of the ball */
    private static final int DEFAULT_SPEED = 3;
    
    /**
     * Constructor to initialize the ball at the specified position.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the Y velocity.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the X velocity.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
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
            return this.x + RADIUS > paddle.getX() && 
                   this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   this.y + RADIUS > paddle.getY() && 
                   this.y - RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x + RADIUS > brick.getX() && 
                   this.x - RADIUS < brick.getX() + brick.getWidth() &&
                   this.y + RADIUS > brick.getY() && 
                   this.y - RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Resets the ball to its initial position.
     */
    public void reset() {
        this.x = 400; // Center of the game window
        this.y = 300; // Center of the game window
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = DEFAULT_SPEED;
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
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