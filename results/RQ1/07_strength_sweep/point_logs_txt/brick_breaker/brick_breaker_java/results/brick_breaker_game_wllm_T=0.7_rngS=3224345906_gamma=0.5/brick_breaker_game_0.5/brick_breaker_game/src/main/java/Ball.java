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
    
    /**
     * Constructor to initialize the ball at the specified position with initial velocity.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Move the ball.
     * This method updates the ball's position based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounce the ball off a surface.
     * This method reverses the appropriate velocity component(s) to simulate bouncing.
     *
     * @param horizontal whether to reverse horizontal velocity
     * @param vertical whether to reverse vertical velocity
     */
    public void bounce(boolean horizontal, boolean vertical) {
        if (horizontal) {
            this.dx = -this.dx;
        }
        if (vertical) {
            this.dy = -this.dy;
        }
    }
    
    /**
     * Check if the ball collides with another object.
     *
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + RADIUS > brick.getX() && 
                    this.x - RADIUS < brick.getX() + brick.getWidth() &&
                    this.y + RADIUS > brick.getY() && 
                    this.y - RADIUS < brick.getY() + brick.getHeight());
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + RADIUS > paddle.getX() && 
                    this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                    this.y + RADIUS > paddle.getY() && 
                    this.y - RADIUS < paddle.getY() + paddle.getHeight());
        }
        return false;
    }
    
    /**
     * Get the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Set the x coordinate of the ball.
     *
     * @param x new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Set the y coordinate of the ball.
     *
     * @param y new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Get the x velocity of the ball.
     *
     * @return x velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Get the y velocity of the ball.
     *
     * @return y velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Set the x velocity of the ball.
     *
     * @param dx new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Set the y velocity of the ball.
     *
     * @param dy new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}