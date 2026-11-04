/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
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
    private static final int RADIUS = 10;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with the given speed.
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
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Changes the direction of the ball when it bounces.
     * This method reverses the Y velocity to simulate a bounce.
     */
    public void bounce() {
        dy = -dy;
    }
    
    /**
     * Checks if the ball collides with another object.
     * This is a simple circle-rectangle collision detection.
     *
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Find the closest point on the brick to the ball
            double closestX = Math.max(brick.getX(), Math.min(x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(y, brick.getY() + brick.getHeight()));
            
            // Calculate distance between ball center and closest point
            double distanceX = x - closestX;
            double distanceY = y - closestY;
            
            // Check if distance is less than radius
            return (distanceX * distanceX + distanceY * distanceY) < (RADIUS * RADIUS);
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Simple rectangle collision detection
            return x + RADIUS > paddle.getX() && 
                   x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   y + RADIUS > paddle.getY() && 
                   y - RADIUS < paddle.getY() + paddle.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the current x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the current x velocity of the ball.
     *
     * @return x velocity of the ball
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the current y velocity of the ball.
     *
     * @return y velocity of the ball
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     *
     * @param dy new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}