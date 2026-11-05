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
    
    /** Horizontal speed of the ball */
    private double dx;
    
    /** Vertical speed of the ball */
    private double dy;
    
    /** Initial speed of the ball */
    private static final double BALL_INITIAL_SPEED = 5.0;
    
    /** Angle of the ball's direction (in radians) */
    private double angle;
    
    /**
     * Constructor to initialize the ball.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param size   size of the ball
     * @param speed  initial speed of the ball
     */
    public Ball(double x, double y, double size, double speed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.dx = speed;
        this.dy = -speed; // Start moving upward
        this.angle = 0.0;
    }
    
    /**
     * Moves the ball according to its current velocity.
     * Updates the ball's position based on its speed and direction.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its vertical velocity.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its horizontal velocity.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x      new X coordinate
     * @param y      new Y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = BALL_INITIAL_SPEED;
        this.dy = -BALL_INITIAL_SPEED;
    }
    
    /**
     * Sets the angle of the ball's direction.
     *
     * @param angle  new angle in radians
     */
    public void setAngle(double angle) {
        this.angle = angle;
        // Recalculate dx and dy based on angle and speed
        double speed = Math.sqrt(dx * dx + dy * dy);
        dx = speed * Math.cos(angle);
        dy = speed * Math.sin(angle);
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other  the object to check intersection with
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