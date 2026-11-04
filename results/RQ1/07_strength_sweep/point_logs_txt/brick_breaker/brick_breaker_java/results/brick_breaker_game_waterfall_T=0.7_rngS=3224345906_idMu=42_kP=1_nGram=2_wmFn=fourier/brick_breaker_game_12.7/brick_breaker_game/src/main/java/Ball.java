/**
 * Ball class represents the ball object that bounces around the screen in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private int radius;
    
    /** X component of the ball's velocity. */
    private double dx;
    
    /** Y component of the ball's velocity. */
    private double dy;
    
    /** Initial speed of the ball. */
    private static final double INITIAL_SPEED = 3.0;

    /**
     * Constructor initializes the ball at the specified position with given radius and speed.
     *
     * @param x Initial X coordinate of the ball
     * @param y Initial Y coordinate of the ball
     * @param radius Radius of the ball
     * @param speed Initial speed of the ball
     */
    public Ball(double x, double y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = speed;
        this.dy = -speed; // Start moving upward
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off a surface by reversing its Y velocity.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Bounces the ball off a surface by reversing its X velocity.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Gets the current X coordinate of the ball.
     *
     * @return X coordinate of the ball
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current Y coordinate of the ball.
     *
     * @return Y coordinate of the ball
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return Radius of the ball
     */
    public int getRadius() {
        return this.radius;
    }
    
    /**
     * Sets the X coordinate of the ball.
     *
     * @param x New X coordinate of the ball
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Sets the Y coordinate of the ball.
     *
     * @param y New Y coordinate of the ball
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Sets the X velocity of the ball.
     *
     * @param dx New X velocity of the ball
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the Y velocity of the ball.
     *
     * @param dy New Y velocity of the ball
     */
    public void setDy(double dy) {
        this.dy = dy;
    }
}