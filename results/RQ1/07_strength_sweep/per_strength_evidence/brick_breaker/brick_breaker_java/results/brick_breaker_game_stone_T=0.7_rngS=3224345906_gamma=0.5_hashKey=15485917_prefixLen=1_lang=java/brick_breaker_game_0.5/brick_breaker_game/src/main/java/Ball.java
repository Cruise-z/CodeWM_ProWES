/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball (diameter) */
    private double size;
    
    /** Horizontal velocity of the ball */
    private double velocityX;
    
    /** Vertical velocity of the ball */
    private double velocityY;
    
    /** Angle of the ball's trajectory */
    private double angle;
    
    /** Speed of the ball */
    private final double speed;
    
    /**
     * Constructor to initialize the ball.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param size   size of the ball (diameter)
     * @param speed  speed of the ball
     */
    public Ball(double x, double y, double size, double speed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
        this.velocityX = speed;
        this.velocityY = -speed; // Start moving upwards
        this.angle = 0.0;
    }
    
    /**
     * Moves the ball according to its velocity.
     * Updates the ball's position based on current velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Bounces the ball off a surface.
     * Reverses the vertical velocity to simulate a bounce.
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Bounces the ball horizontally.
     * Reverses the horizontal velocity.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Sets the angle of the ball's trajectory.
     * This affects the direction of the ball after bouncing off the paddle.
     *
     * @param angle the new angle value
     */
    public void setAngle(double angle) {
        this.angle = angle;
        // Recalculate velocities based on angle and speed
        velocityX = speed * angle;
        velocityY = -Math.sqrt(speed * speed - velocityX * velocityX);
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x the new X coordinate
     * @param y the new Y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = -speed;
        this.angle = 0.0;
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple circle-rectangle intersection
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (size / 2) * (size / 2);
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
     * Gets the size of the ball.
     *
     * @return size
     */
    public double getSize() {
        return size;
    }
}