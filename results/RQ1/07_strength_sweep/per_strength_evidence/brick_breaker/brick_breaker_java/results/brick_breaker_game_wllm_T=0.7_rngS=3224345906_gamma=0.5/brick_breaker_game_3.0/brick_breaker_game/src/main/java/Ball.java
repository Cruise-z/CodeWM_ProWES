/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double velocityX;
    
    /** Y velocity of the ball. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Constructor for the Ball class.
     * 
     * @param x Initial X coordinate of the ball.
     * @param y Initial Y coordinate of the ball.
     * @param initialSpeed Initial speed of the ball.
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed; // Start moving upward
    }
    
    /** Moves the ball based on its current velocity. */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /** Bounces the ball off a horizontal surface (like the top or bottom wall). */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /** Bounces the ball off a vertical surface (like the left or right wall). */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Sets the X velocity of the ball.
     * 
     * @param velocityX The new X velocity.
     */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Sets the Y velocity of the ball.
     * 
     * @param velocityY The new Y velocity.
     */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
    
    /**
     * Gets the current X coordinate of the ball.
     * 
     * @return The X coordinate of the ball.
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current Y coordinate of the ball.
     * 
     * @return The Y coordinate of the ball.
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Resets the ball's position to the center of the game area.
     * 
     * @param x New X coordinate to reset to.
     * @param y New Y coordinate to reset to.
     */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other The object to check intersection with.
     * @return true if the ball intersects with the other object, false otherwise.
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x >= paddle.getX() && 
                   this.x <= paddle.getX() + paddle.getWidth() &&
                   this.y >= paddle.getY() && 
                   this.y <= paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Simple circle-rectangle intersection check
            double closestX = Math.max(brick.getX(), Math.min(this.x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(this.y, brick.getY() + brick.getHeight()));
            
            double distanceX = this.x - closestX;
            double distanceY = this.y - closestY;
            
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared <= (BALL_RADIUS * BALL_RADIUS);
        }
        return false;
    }
}