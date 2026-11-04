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
     * Constructor to initialize the ball at a given position with initial speed.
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
     * Move the ball based on its current velocity.
     * In a real implementation, this would be called repeatedly in the game loop.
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
     * Set the angle of the ball's trajectory.
     * This affects the X component of the velocity.
     *
     * @param angle angle in range [-0.5, 0.5]
     */
    public void setAngle(double angle) {
        // Normalize the angle to [-0.5, 0.5] range
        if (angle < -0.5) angle = -0.5;
        if (angle > 0.5) angle = 0.5;
        
        // Adjust the X velocity based on angle
        velocityX = angle * SPEED;
    }
    
    /**
     * Reset the ball to center position.
     *
     * @param x reset X coordinate
     * @param y reset Y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }
    
    /**
     * Check if the ball intersects with another object.
     * This method uses a simple circle-rectangle intersection test.
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the closest point on the rectangle to the circle
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate distance between circle's center and closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the radius, they're colliding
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
}