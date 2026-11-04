/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size (diameter) of the ball */
    private int size;
    
    /** Horizontal speed of the ball */
    private double dx;
    
    /** Vertical speed of the ball */
    private double dy;
    
    /** Speed of the ball */
    private double speed;
    
    /** Angle of the ball's direction */
    private double angle;
    
    /**
     * Constructor to initialize the ball.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param size   size (diameter) of the ball
     * @param speed  initial speed of the ball
     */
    public Ball(double x, double y, int size, double speed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
        this.dx = speed;
        this.dy = -speed; // Start moving upwards
        this.angle = 0.0;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball horizontally (changes x-direction).
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Bounces the ball vertically (changes y-direction).
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x new X coordinate
     * @param y new Y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Sets the angle of the ball's direction.
     *
     * @param angle new angle value
     */
    public void setAngle(double angle) {
        this.angle = angle;
        // Recalculate dx and dy based on angle and speed
        this.dx = speed * Math.sin(angle);
        this.dy = -speed * Math.cos(angle);
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the rectangle to the ball's center
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate distance between ball's center and closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // Check if the distance is less than the ball's radius
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (size / 2.0) * (size / 2.0);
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
    public int getSize() {
        return size;
    }
}