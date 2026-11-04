/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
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
        this.velocityY = -speed; // Start moving upwards
    }
    
    /**
     * Update the ball's position based on its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Make the ball bounce off a surface by reversing its Y velocity.
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Make the ball bounce off a surface by reversing its X velocity.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Reset the ball to the center of the screen.
     *
     * @param x new X coordinate
     * @param y new Y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }
    
    /**
     * Check if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Get the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the Y coordinate of the ball.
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
    
    /**
     * Set the angle of the ball's trajectory.
     *
     * @param angle the new angle (between -0.5 and 0.5)
     */
    public void setAngle(double angle) {
        // Normalize angle to [-0.5, 0.5]
        angle = Math.max(-0.5, Math.min(0.5, angle));
        
        // Calculate new velocities based on angle
        velocityX = angle * SPEED * 2;
        velocityY = -Math.sqrt(SPEED * SPEED - velocityX * velocityX);
    }
}