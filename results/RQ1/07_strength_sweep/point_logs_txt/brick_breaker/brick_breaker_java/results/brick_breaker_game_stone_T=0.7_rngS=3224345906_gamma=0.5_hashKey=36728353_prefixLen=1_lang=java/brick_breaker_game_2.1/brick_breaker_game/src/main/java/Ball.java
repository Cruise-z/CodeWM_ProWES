/**
 * Ball class represents the ball that bounces around the screen.
 * This class handles the ball's position, velocity, and movement.
 */
public class Ball {
    
    /** Radius of the ball. */
    private int radius;
    
    /** X coordinate of the ball's center. */
    private int x;
    
    /** Y coordinate of the ball's center. */
    private int y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /**
     * Constructs a new Ball with specified properties.
     *
     * @param radius the radius of the ball
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param dx     the x velocity of the ball
     * @param dy     the y velocity of the ball
     */
    public Ball(int radius, int x, int y, double dx, double dy) {
        this.radius = radius;
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += dx;
        this.y += dy;
    }
    
    /**
     * Bounces the ball off surfaces by reversing its velocity.
     */
    public void bounce() {
        this.dx = -this.dx;
        this.dy = -this.dy;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return radius;
    }
    
    /**
     * Gets the x coordinate of the ball's center.
     *
     * @return the x coordinate of the ball's center
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball's center.
     *
     * @return the y coordinate of the ball's center
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the x velocity of the ball.
     *
     * @return the x velocity of the ball
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     *
     * @return the y velocity of the ball
     */
    public double getDy() {
        return dy;
    }
    
    /**
     * Sets the x coordinate of the ball's center.
     *
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the ball's center.
     *
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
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
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple circle-rectangle intersection check
        int closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        int distanceX = x - closestX;
        int distanceY = y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared <= (radius * radius);
    }
}