/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private double size;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /**
     * Constructor to initialize the ball with given parameters.
     *
     * @param x      X coordinate of the ball
     * @param y      Y coordinate of the ball
     * @param size   Size of the ball
     * @param dx     Horizontal velocity of the ball
     * @param dy     Vertical velocity of the ball
     */
    public Ball(double x, double y, double size, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Move the ball based on its current velocity.
     * This method updates the ball's position.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Handle bouncing of the ball off surfaces.
     * This method modifies the ball's velocity when it bounces.
     */
    public void bounce() {
        // Bounce logic is handled in Game class
    }
    
    /**
     * Check if the ball intersects with another object.
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + size > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + size > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + size > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + size > brick.getY();
        }
        return false;
    }
    
    /**
     * Get the X coordinate of the ball.
     *
     * @return X coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the Y coordinate of the ball.
     *
     * @return Y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the size of the ball.
     *
     * @return Size of the ball
     */
    public double getSize() {
        return size;
    }
    
    /**
     * Get the horizontal velocity of the ball.
     *
     * @return Horizontal velocity of the ball
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Get the vertical velocity of the ball.
     *
     * @return Vertical velocity of the ball
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Set the X coordinate of the ball.
     *
     * @param x New X coordinate of the ball
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Set the Y coordinate of the ball.
     *
     * @param y New Y coordinate of the ball
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Set the horizontal velocity of the ball.
     *
     * @param dx New horizontal velocity of the ball
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Set the vertical velocity of the ball.
     *
     * @param dy New vertical velocity of the ball
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}