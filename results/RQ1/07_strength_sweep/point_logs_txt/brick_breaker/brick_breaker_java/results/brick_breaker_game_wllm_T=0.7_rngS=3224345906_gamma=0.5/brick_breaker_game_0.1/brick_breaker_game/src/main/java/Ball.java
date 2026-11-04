/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Constructor to initialize the ball at the specified position with initial velocity */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed; // Start moving upward
    }
    
    /**
     * Moves the ball based on its current position and velocity.
     * This method should be called regularly to update the ball's position.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface by reversing its velocity.
     * This method modifies the ball's dx and dy values.
     */
    public void bounce() {
        dy = -dy;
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
            return x + RADIUS > paddle.getX() && 
                   x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   y + RADIUS > paddle.getY() && 
                   y - RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            if (brick.isDestroyed()) {
                return false;
            }
            return x + RADIUS > brick.getX() && 
                   x - RADIUS < brick.getX() + brick.getWidth() &&
                   y + RADIUS > brick.getY() && 
                   y - RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the x velocity of the ball.
     *
     * @return x velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     *
     * @return y velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the x coordinate of the ball.
     *
     * @param x the new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the ball.
     *
     * @param y the new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx the new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     *
     * @param dy the new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}