/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and its bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private double size;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Default size of the ball. */
    private static final double DEFAULT_SIZE = 10.0;
    
    /** Default horizontal speed of the ball. */
    private static final double DEFAULT_DX = 5.0;
    
    /** Default vertical speed of the ball. */
    private static final double DEFAULT_DY = 5.0;
    
    /**
     * Constructor initializes the ball with given position and velocity.
     *
     * @param x X coordinate of the ball's center
     * @param y Y coordinate of the ball's center
     * @param dx Horizontal velocity
     * @param dy Vertical velocity
     */
    public Ball(double x, double y, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.size = DEFAULT_SIZE;
        this.dx = dx;
        this.dy = dy;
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
     * This method reverses the vertical velocity to simulate a bounce.
     */
    public void bounce() {
        dy = -dy;
    }
    
    /**
     * Checks if this ball intersects with another object (brick or paddle).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + size/2 > brick.getX() && 
                   x - size/2 < brick.getX() + brick.getWidth() &&
                   y + size/2 > brick.getY() && 
                   y - size/2 < brick.getY() + brick.getHeight();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + size/2 > paddle.getX() && 
                   x - size/2 < paddle.getX() + paddle.getWidth() &&
                   y + size/2 > paddle.getY() && 
                   y - size/2 < paddle.getY() + paddle.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the X coordinate of the ball's center.
     *
     * @return X coordinate of the ball's center
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball's center.
     *
     * @return Y coordinate of the ball's center
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return Size of the ball
     */
    public double getSize() {
        return size;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return Horizontal velocity of the ball
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return Vertical velocity of the ball
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx New horizontal velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy New vertical velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}