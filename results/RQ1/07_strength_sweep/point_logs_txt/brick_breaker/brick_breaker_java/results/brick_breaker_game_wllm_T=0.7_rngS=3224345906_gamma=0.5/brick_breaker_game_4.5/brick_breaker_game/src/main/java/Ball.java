/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** X component of the ball's velocity. */
    private double velocityX;
    
    /** Y component of the ball's velocity. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Constructor to initialize the ball at the specified position with initial speed. */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed; // Start moving upward
    }
    
    /** Updates the ball's position based on its velocity. */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /** Changes the ball's horizontal velocity direction. */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /** Changes the ball's vertical velocity direction. */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /** Gets the current X coordinate of the ball. */
    public double getX() {
        return this.x;
    }
    
    /** Gets the current Y coordinate of the ball. */
    public double getY() {
        return this.y;
    }
    
    /** Gets the radius of the ball. */
    public int getRadius() {
        return RADIUS;
    }
    
    /** Sets the X component of the ball's velocity. */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /** Sets the Y component of the ball's velocity. */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
    
    /** Resets the ball to the center position. */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /** Checks if the ball intersects with another object (like a brick or paddle). */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
}