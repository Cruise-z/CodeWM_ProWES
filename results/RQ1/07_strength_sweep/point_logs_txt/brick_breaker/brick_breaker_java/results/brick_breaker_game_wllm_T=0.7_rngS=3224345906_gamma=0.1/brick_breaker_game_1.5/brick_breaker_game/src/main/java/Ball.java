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
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /**
     * Constructor to initialize the ball at the specified position with initial velocity.
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param initialSpeed initial speed of the ball
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.dx = initialSpeed;
        this.dy = -initialSpeed; // Start moving upward
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method would typically be called in a game loop.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing appropriate velocity components.
     * @param dxChange change to apply to x velocity
     * @param dyChange change to apply to y velocity
     */
    public void bounce(double dxChange, double dyChange) {
        this.dx += dxChange;
        this.dy += dyChange;
    }
    
    /**
     * Sets the x velocity of the ball.
     * @param dx new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     * @param dy new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Gets the x coordinate of the ball.
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the x velocity of the ball.
     * @return x velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     * @return y velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Gets the size of the ball.
     * @return size
     */
    public int getSize() {
        return SIZE;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x < paddle.getX() + paddle.getWidth() &&
                    this.x + SIZE > paddle.getX() &&
                    this.y < paddle.getY() + paddle.getHeight() &&
                    this.y + SIZE > paddle.getY());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x < brick.getX() + brick.getWidth() &&
                    this.x + SIZE > brick.getX() &&
                    this.y < brick.getY() + brick.getHeight() &&
                    this.y + SIZE > brick.getY());
        }
        return false;
    }
}