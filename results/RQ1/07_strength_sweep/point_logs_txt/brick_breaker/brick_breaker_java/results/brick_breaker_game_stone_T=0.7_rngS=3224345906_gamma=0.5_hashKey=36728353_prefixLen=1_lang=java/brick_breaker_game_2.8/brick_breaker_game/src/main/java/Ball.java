/**
 * Ball class represents the ball that bounces around the screen.
 * The ball moves and bounces off walls, paddle, and bricks.
 */
public class Ball {
    
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private final int radius;
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Initial speed of the ball. */
    private static final double BALL_SPEED = 3.0;
    
    /**
     * Constructs a new Ball with the specified position, radius, and speed.
     *
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param radius the radius of the ball
     * @param speed  the initial speed of the ball
     */
    public Ball(double x, double y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = speed;
        this.dy = -speed; // Start moving upward
    }
    
    /**
     * Moves the ball according to its current velocity.
     * Updates the ball's position based on its dx and dy values.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     * This method modifies the ball's dx and dy values to simulate bouncing.
     */
    public void bounce() {
        // In a real implementation, this would be called when collisions occur
        // For now, it's just a placeholder method
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the object to the ball
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the ball's radius, they intersect
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (radius * radius);
    }
    
    /**
     * Gets the x coordinate of the ball's center.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball's center.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return radius;
    }
    
    /**
     * Gets the horizontal speed of the ball.
     *
     * @return the horizontal speed
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the vertical speed of the ball.
     *
     * @return the vertical speed
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the horizontal speed of the ball.
     *
     * @param dx the new horizontal speed
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical speed of the ball.
     *
     * @param dy the new vertical speed
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Sets the x coordinate of the ball's center.
     *
     * @param x the new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the ball's center.
     *
     * @param y the new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
}