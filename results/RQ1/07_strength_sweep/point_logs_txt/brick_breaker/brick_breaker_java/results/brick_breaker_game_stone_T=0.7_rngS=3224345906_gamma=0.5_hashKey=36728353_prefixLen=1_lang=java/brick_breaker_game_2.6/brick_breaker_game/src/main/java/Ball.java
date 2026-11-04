/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private final double radius;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /**
     * Constructs a new Ball with the specified position and velocity.
     *
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param radius the radius of the ball
     * @param dx     the x velocity of the ball
     * @param dy     the y velocity of the ball
     */
    public Ball(double x, double y, double radius, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Reverses the ball's x velocity (bounce off vertical surface).
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Reverses the ball's y velocity (bounce off horizontal surface).
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx the new x velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     *
     * @param dy the new y velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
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
    public double getRadius() {
        return radius;
    }
    
    /**
     * Checks if this ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // For simplicity, assuming other is a rectangle-like object with x, y, width, height
        // Calculate the closest point on the rectangle to the ball
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // If the distance is less than the ball's radius, they intersect
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (this.radius * this.radius);
    }
}