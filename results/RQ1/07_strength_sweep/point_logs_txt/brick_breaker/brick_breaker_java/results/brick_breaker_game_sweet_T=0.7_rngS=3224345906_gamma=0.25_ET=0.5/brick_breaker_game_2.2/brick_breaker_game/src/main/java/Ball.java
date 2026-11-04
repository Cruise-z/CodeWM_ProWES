/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Radius of the ball */
    private double radius;
    
    /** Velocity in X direction */
    private double dx;
    
    /** Velocity in Y direction */
    private double dy;

    /**
     * Constructor for Ball class.
     * @param x X coordinate of the ball
     * @param y Y coordinate of the ball
     * @param radius Radius of the ball
     */
    public Ball(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = 2.0; // Default horizontal velocity
        this.dy = -2.0; // Default vertical velocity
    }

    /**
     * Move the ball.
     * This method updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Bounce the ball.
     * This method reverses the ball's vertical velocity to simulate a bounce.
     */
    public void bounce() {
        this.dy = -this.dy;
    }

    /**
     * Check if the ball intersects with another object.
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + this.radius > brick.getX() && 
                    this.x - this.radius < brick.getX() + brick.getWidth() &&
                    this.y + this.radius > brick.getY() && 
                    this.y - this.radius < brick.getY() + brick.getHeight());
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + this.radius > paddle.getX() && 
                    this.x - this.radius < paddle.getX() + paddle.getWidth() &&
                    this.y + this.radius > paddle.getY() && 
                    this.y - this.radius < paddle.getY() + paddle.getHeight());
        }
        return false;
    }

    /**
     * Get the X coordinate of the ball.
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Get the Y coordinate of the ball.
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Get the radius of the ball.
     * @return the radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Get the horizontal velocity of the ball.
     * @return the horizontal velocity
     */
    public double getDX() {
        return dx;
    }

    /**
     * Get the vertical velocity of the ball.
     * @return the vertical velocity
     */
    public double getDY() {
        return dy;
    }

    /**
     * Set the X coordinate of the ball.
     * @param x the new X coordinate
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Set the Y coordinate of the ball.
     * @param y the new Y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Set the horizontal velocity of the ball.
     * @param dx the new horizontal velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }

    /**
     * Set the vertical velocity of the ball.
     * @param dy the new vertical velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}