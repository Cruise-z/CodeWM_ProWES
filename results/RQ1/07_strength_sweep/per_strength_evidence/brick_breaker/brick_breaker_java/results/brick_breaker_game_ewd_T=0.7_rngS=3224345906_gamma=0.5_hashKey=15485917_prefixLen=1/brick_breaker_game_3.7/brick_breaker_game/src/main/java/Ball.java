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
    private int radius;
    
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
    public Ball(double x, double y, int radius, double speedX, double speedY) {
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
        // Normalize direction to [-1, 1] range
        double normalizedDirection = Math.max(-1.0, Math.min(1.0, direction * 2));
        // Adjust horizontal speed based on direction (keeping magnitude constant)
        speedX = normalizedDirection * Math.abs(speedX);
    }

    /**
     * Checks if this ball intersects with another object (e.g., paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the closest point on the rectangle to the ball's center
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate distance between ball's center and closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // Calculate the distance squared (avoiding sqrt for performance)
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        // Check if distance squared is less than or equal to radius squared
        return distanceSquared <= (radius * radius);
    }

    /**
     * Resets the ball's position to the specified coordinates.
     *
     * @param x X coordinate to reset to
     * @param y Y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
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
    public int getRadius() {
        return radius;
    }
}