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
    private final double speed;
    
    /**
     * Constructor to initialize the ball at the specified position with given speed.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random angle to make the game more interesting
        this.velocityX = speed * 0.707; // sqrt(2)/2
        this.velocityY = -speed * 0.707; // sqrt(2)/2
    }
    
    /**
     * Move the ball according to its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Bounce the ball horizontally (reverse X velocity).
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Bounce the ball vertically (reverse Y velocity).
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Reset the ball to the specified position.
     *
     * @param x new X coordinate
     * @param y new Y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity to initial values
        this.velocityX = speed * 0.707;
        this.velocityY = -speed * 0.707;
    }
    
    /**
     * Set the angle of the ball's trajectory.
     * This affects the X component of the velocity.
     *
     * @param angle normalized angle (-0.5 to 0.5)
     */
    public void setAngle(double angle) {
        // Clamp angle to valid range
        angle = Math.max(-0.5, Math.min(0.5, angle));
        // Calculate new velocities based on angle
        velocityX = angle * speed * 2; // Scale the angle to affect speed
        // Ensure vertical velocity stays positive (upward direction)
        velocityY = -Math.sqrt(speed * speed - velocityX * velocityX);
    }
    
    /**
     * Check if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Get the current X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the current Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return y;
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