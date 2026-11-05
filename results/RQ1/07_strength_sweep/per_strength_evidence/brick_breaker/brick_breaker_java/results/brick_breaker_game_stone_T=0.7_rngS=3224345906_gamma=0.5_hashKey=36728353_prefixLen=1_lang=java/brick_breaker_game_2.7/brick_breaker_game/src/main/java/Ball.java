/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the ball's movement, position, and bouncing physics.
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
     * Constructs a new Ball with the specified position, radius, and initial speed.
     *
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param radius the radius of the ball
     * @param speed  the initial speed of the ball
     */
    public Ball(int x, int y, int radius, double speed) {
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
        // In a real implementation, this would handle bouncing logic
        // For now, it's a placeholder that could be expanded
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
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
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx the new horizontal velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy the new vertical velocity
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