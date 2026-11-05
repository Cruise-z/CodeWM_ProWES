/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Velocity in x direction */
    private double velocityX;
    
    /** Velocity in y direction */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Speed of the ball */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     * 
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     * @param initialSpeed the initial speed of the ball
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed; // Start moving upwards
    }
    
    /**
     * Updates the ball position based on its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the appropriate velocity component.
     * 
     * @param horizontal whether to bounce horizontally (x-axis)
     * @param vertical whether to bounce vertically (y-axis)
     */
    public void bounce(boolean horizontal, boolean vertical) {
        if (horizontal) {
            this.velocityX = -this.velocityX;
        }
        if (vertical) {
            this.velocityY = -this.velocityY;
        }
    }
    
    /**
     * Bounces the ball off the x-axis (horizontal surface).
     */
    public void bounceX() {
        this.bounce(true, false);
    }
    
    /**
     * Bounces the ball off the y-axis (vertical surface).
     */
    public void bounceY() {
        this.bounce(false, true);
    }
    
    /**
     * Sets the direction of the ball based on a normalized value.
     * 
     * @param direction a normalized value between -0.5 and 0.5 representing the hit position
     */
    public void setDirection(double direction) {
        // Normalize direction to be between -1 and 1
        double normalizedDirection = Math.max(-1.0, Math.min(1.0, direction * 2));
        // Adjust velocity based on direction
        this.velocityX = normalizedDirection * SPEED;
    }
    
    /**
     * Resets the ball to the specified position.
     * 
     * @param x the x coordinate to reset to
     * @param y the y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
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
     * Gets the x coordinate of the ball.
     * 
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * 
     * @return the y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     * 
     * @return the radius
     */
    public int getRadius() {
        return RADIUS;
    }
}