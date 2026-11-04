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
     * Updates the ball's position based on its speed.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }

    /**
     * Makes the ball bounce off a surface by reversing its horizontal speed.
     */
    public void bounceX() {
        speedX = -speedX;
    }

    /**
     * Makes the ball bounce off a surface by reversing its vertical speed.
     */
    public void bounceY() {
        speedY = -speedY;
    }

    /**
     * Sets the horizontal direction of the ball based on a normalized value.
     * 
     * @param direction Normalized direction value (-0.5 to 0.5)
     */
    public void setDirection(double direction) {
        // Adjust the horizontal speed based on the hit position
        // Keep the vertical speed constant
        speedX = direction * 6.0; // Scale the direction to a reasonable speed
    }

    /**
     * Checks if the ball intersects with another object (e.g., paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the closest point on the rectangle to the ball's center
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the radius, they intersect
        return (distanceX * distanceX + distanceY * distanceY) < (radius * radius);
    }

    /**
     * Resets the ball's position to the specified coordinates.
     *
     * @param newX New X coordinate
     * @param newY New Y coordinate
     */
    public void reset(double newX, double newY) {
        x = newX;
        y = newY;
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