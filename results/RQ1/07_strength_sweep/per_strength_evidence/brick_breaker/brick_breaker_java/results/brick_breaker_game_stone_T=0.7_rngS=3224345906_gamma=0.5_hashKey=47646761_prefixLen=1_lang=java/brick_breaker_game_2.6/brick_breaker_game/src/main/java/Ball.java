/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Velocity in X direction */
    private double velocityX;
    
    /** Velocity in Y direction */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Speed of the ball */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = speed;
    }
    
    /**
     * Move the ball according to its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounce the ball off a surface by reversing the Y velocity.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Bounce the ball off a surface by reversing the X velocity.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Set the angle of the ball's trajectory.
     * 
     * @param angle the angle to set (between -0.5 and 0.5)
     */
    public void setAngle(double angle) {
        // Normalize the angle to be between -0.5 and 0.5
        angle = Math.max(-0.5, Math.min(0.5, angle));
        
        // Calculate new velocities based on the angle
        // The angle affects only the X component, keeping the speed constant
        double speed = Math.sqrt(velocityX * velocityX + velocityY * velocityY);
        this.velocityX = angle * speed * 2;  // Scale the angle to affect the speed
        this.velocityY = -Math.abs(this.velocityY);  // Ensure it always goes upward
    }
    
    /**
     * Check if the ball intersects with another object (like paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Reset the ball to the specified position.
     * 
     * @param x the new X coordinate
     * @param y the new Y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = SPEED;
    }
    
    /**
     * Get the current X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Get the current Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Get the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return RADIUS;
    }
}