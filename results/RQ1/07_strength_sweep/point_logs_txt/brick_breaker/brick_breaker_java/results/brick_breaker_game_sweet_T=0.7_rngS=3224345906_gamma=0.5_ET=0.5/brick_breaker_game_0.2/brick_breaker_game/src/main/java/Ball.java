/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double velocityX;
    
    /** Y velocity of the ball */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Constructor to initialize the ball at the specified position with initial speed */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction (for simplicity, we'll use a fixed direction)
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method should be called each frame to update the ball's position.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Makes the ball bounce off surfaces.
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
     * Checks if the ball collides with another object (brick or paddle).
     * 
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Simple rectangle collision detection
            return x + BALL_RADIUS > brick.getX() && 
                   x - BALL_RADIUS < brick.getX() + brick.getWidth() &&
                   y + BALL_RADIUS > brick.getY() && 
                   y - BALL_RADIUS < brick.getY() + brick.getHeight();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Simple rectangle collision detection
            return x + BALL_RADIUS > paddle.getX() && 
                   x - BALL_RADIUS < paddle.getX() + paddle.getWidth() &&
                   y + BALL_RADIUS > paddle.getY() && 
                   y - BALL_RADIUS < paddle.getY() + paddle.getHeight();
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