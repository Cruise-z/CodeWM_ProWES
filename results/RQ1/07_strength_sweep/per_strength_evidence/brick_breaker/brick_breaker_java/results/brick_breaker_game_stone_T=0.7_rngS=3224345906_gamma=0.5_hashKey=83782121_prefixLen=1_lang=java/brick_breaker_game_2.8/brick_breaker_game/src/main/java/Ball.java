/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity in X direction. */
    private double velocityX;
    
    /** Velocity in Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor initializes the ball at the specified position.
     *
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface in the X direction.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Bounces the ball off a surface in the Y direction.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Sets the horizontal direction of the ball.
     * 
     * @param direction horizontal direction (-0.5 to 0.5)
     */
    public void setDirection(double direction) {
        // Normalize direction to keep speed consistent
        double angle = direction * Math.PI / 2; // Convert to radians
        this.velocityX = Math.sin(angle) * SPEED;
        // Ensure vertical speed is always positive (upward direction)
        this.velocityY = -Math.abs(Math.cos(angle) * SPEED);
    }
    
    /**
     * Resets the ball to the center of the screen.
     * 
     * @param x x coordinate to reset to
     * @param y y coordinate to reset to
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
            return (this.x + RADIUS > paddle.getX() && 
                   this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   this.y + RADIUS > paddle.getY() && 
                   this.y - RADIUS < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + RADIUS > brick.getX() && 
                   this.x - RADIUS < brick.getX() + brick.getWidth() &&
                   this.y + RADIUS > brick.getY() && 
                   this.y - RADIUS < brick.getY() + brick.getHeight());
        }
        return false;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return RADIUS;
    }
}