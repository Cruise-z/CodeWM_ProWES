/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing behavior, and collision detection.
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
     * Constructor initializes the ball with given position, radius, and initial speeds.
     *
     * @param x      X coordinate of the ball's center
     * @param y      Y coordinate of the ball's center
     * @param radius Radius of the ball
     * @param speedX Initial horizontal speed
     * @param speedY Initial vertical speed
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
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Makes the ball bounce off surfaces.
     *
     * @param horizontalBounce If true, reverses horizontal direction
     * @param verticalBounce If true, reverses vertical direction
     */
    public void bounce(boolean horizontalBounce, boolean verticalBounce) {
        if (horizontalBounce) {
            this.speedX = -this.speedX;
        }
        if (verticalBounce) {
            this.speedY = -this.speedY;
        }
    }

    /**
     * Checks if this ball intersects with another object (paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the closest point on the object to the ball's center
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate distance between ball's center and closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // Calculate distance squared
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        // Check if distance squared is less than or equal to radius squared
        return distanceSquared <= (this.radius * this.radius);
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
     * Sets the X coordinate of the ball's center.
     *
     * @param x New X coordinate
     */
    public void setX(double x) {
        this.x = x;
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
     * Sets the Y coordinate of the ball's center.
     *
     * @param y New Y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return Radius of the ball
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Gets the horizontal speed of the ball.
     *
     * @return Horizontal speed of the ball
     */
    public double getSpeedX() {
        return speedX;
    }

    /**
     * Gets the vertical speed of the ball.
     *
     * @return Vertical speed of the ball
     */
    public double getSpeedY() {
        return speedY;
    }

    /**
     * Sets the speed of the ball.
     *
     * @param speedX New horizontal speed
     * @param speedY New vertical speed
     */
    public void setSpeed(double speedX, double speedY) {
        this.speedX = speedX;
        this.speedY = speedY;
    }
}