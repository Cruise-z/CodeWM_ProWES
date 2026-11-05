/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and intersection checks.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private double radius;
    
    /** Horizontal speed of the ball. */
    private double speedX;
    
    /** Vertical speed of the ball. */
    private double speedY;

    /**
     * Constructor initializes the ball with given position and speed.
     *
     * @param x      X coordinate of the ball's center
     * @param y      Y coordinate of the ball's center
     * @param radius Radius of the ball
     * @param speedX Horizontal speed of the ball
     * @param speedY Vertical speed of the ball
     */
    public Ball(double x, double y, double radius, double speedX, double speedY) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speedX = speedX;
        this.speedY = speedY;
    }

    /**
     * Moves the ball according to its current speed.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }

    /**
     * Makes the ball bounce off a surface by reversing its vertical speed.
     */
    public void bounceY() {
        speedY = -speedY;
    }

    /**
     * Makes the ball bounce off a surface by reversing its horizontal speed.
     */
    public void bounceX() {
        speedX = -speedX;
    }

    /**
     * Sets the direction of the ball based on a normalized value.
     * This affects the horizontal speed while keeping the vertical speed constant.
     *
     * @param direction Normalized direction value (-0.5 to 0.5)
     */
    public void setDirection(double direction) {
        // Normalize direction to be between -1 and 1
        if (direction < -1) direction = -1;
        if (direction > 1) direction = 1;
        
        // Adjust horizontal speed based on direction
        // Keep the vertical speed constant
        speedX = direction * 5.0; // Scale factor for speed adjustment
    }

    /**
     * Checks if this ball intersects with another object (e.g., paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the closest point on the object to the ball
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate distance between ball center and closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // Calculate the distance squared
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        // Check if distance squared is less than or equal to radius squared
        return distanceSquared <= (radius * radius);
    }

    /**
     * Resets the ball to a specified position.
     *
     * @param x X coordinate to reset the ball to
     * @param y Y coordinate to reset the ball to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset speed to initial values
        this.speedX = 3.0;
        this.speedY = -3.0;
    }

    /**
     * Gets the X coordinate of the ball's center.
     *
     * @return X coordinate of the ball's center
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the ball's center.
     *
     * @return Y coordinate of the ball's center
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return Radius of the ball
     */
    public double getRadius() {
        return radius;
    }
}