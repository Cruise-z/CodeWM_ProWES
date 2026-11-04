/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private int radius;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Speed of the ball. */
    private double speed;
    
    /** Constructor initializes the ball at the specified position with given radius and speed. */
    public Ball(double x, double y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speed = speed;
        // Initialize with a random direction
        this.dx = speed;
        this.dy = -speed;
    }
    
    /** Updates the ball's position based on its velocity. */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /** Makes the ball bounce off surfaces. */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            this.dx = -this.dx;
        } else {
            this.dy = -this.dy;
        }
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (this.radius * this.radius);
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