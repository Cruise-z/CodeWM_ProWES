/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X component of the ball's velocity. */
    private double velocityX;
    
    /** Y component of the ball's velocity. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;
    
    /**
     * Constructor initializes the ball at the specified position with default speed.
     *
     * @param x Initial X coordinate of the ball.
     * @param y Initial Y coordinate of the ball.
     * @param speed Initial speed of the ball.
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = -speed; // Start moving upward
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method is called every frame to update the ball's position.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the Y velocity.
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the X velocity.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Sets the direction of the ball based on given X and Y components.
     *
     * @param xComponent X component of the new direction.
     * @param yComponent Y component of the new direction.
     */
    public void setDirection(double xComponent, double yComponent) {
        // Normalize the direction vector
        double magnitude = Math.sqrt(xComponent * xComponent + yComponent * yComponent);
        if (magnitude > 0) {
            velocityX = (xComponent / magnitude) * DEFAULT_SPEED;
            velocityY = (yComponent / magnitude) * DEFAULT_SPEED;
        }
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x New X coordinate to reset to.
     * @param y New Y coordinate to reset to.
     */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }
    
    /**
     * Gets the current X coordinate of the ball.
     *
     * @return The X coordinate of the ball.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the ball.
     *
     * @return The Y coordinate of the ball.
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return The radius of the ball.
     */
    public int getRadius() {
        return RADIUS;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * This is a simplified circle-rectangle intersection check.
     *
     * @param other The object to check intersection with.
     * @return true if the ball intersects with the other object, false otherwise.
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Simple rectangle collision detection
            return x + RADIUS > paddle.getX() && 
                   x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   y + RADIUS > paddle.getY() && 
                   y - RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Simple rectangle collision detection
            return x + RADIUS > brick.getX() && 
                   x - RADIUS < brick.getX() + brick.getWidth() &&
                   y + RADIUS > brick.getY() && 
                   y - RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }
}