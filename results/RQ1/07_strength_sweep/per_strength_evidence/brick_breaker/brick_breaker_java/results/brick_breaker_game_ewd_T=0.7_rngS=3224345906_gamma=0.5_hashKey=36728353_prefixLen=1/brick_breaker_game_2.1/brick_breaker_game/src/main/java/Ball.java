/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private final int radius;
    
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
    public Ball(double x, double y, int radius, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the direction of the ball when it bounces.
     * This method reverses the y velocity to simulate a bounce.
     */
    public void bounce() {
        this.dy = -this.dy;
    }
    
    /**
     * Checks if this ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (this.radius * this.radius);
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
     * Gets the x velocity of the ball.
     *
     * @return the x velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     *
     * @return the y velocity
     */
    public double getDy() {
        return dy;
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