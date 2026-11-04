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
    
    /** Speed of the ball */
    private static final int BALL_SPEED = 3;
    
    /**
     * Constructor to initialize the ball at a given position with initial speed
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed; // Start moving upwards
    }
    
    /**
     * Updates the ball's position based on its velocity
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its velocity
     */
    public void bounce() {
        this.dy = -this.dy;
    }
    
    /**
     * Bounces the ball in the X direction
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Bounces the ball in the Y direction
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Sets the direction of the ball
     * @param dx horizontal direction (-1, 0, or 1)
     * @param dy vertical direction (-1 or 1)
     */
    public void setDirection(int dx, int dy) {
        this.dx = dx * BALL_SPEED;
        this.dy = dy * BALL_SPEED;
    }
    
    /**
     * Resets the ball's position to the center of the screen
     * @param x new x coordinate
     * @param y new y coordinate
     */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = BALL_SPEED;
        this.dy = -BALL_SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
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
     * Gets the x coordinate of the ball
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball
     * @return radius
     */
    public int getRadius() {
        return RADIUS;
    }
}