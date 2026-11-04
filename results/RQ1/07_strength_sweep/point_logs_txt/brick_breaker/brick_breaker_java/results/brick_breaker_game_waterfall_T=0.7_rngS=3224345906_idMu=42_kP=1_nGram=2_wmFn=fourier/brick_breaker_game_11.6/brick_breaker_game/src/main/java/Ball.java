/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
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
    
    /** Constructor initializes the ball with position, radius, and speed. */
    public Ball(double x, double y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speed = speed;
        // Initialize with a diagonal direction
        this.dx = speed;
        this.dy = -speed;
    }
    
    /** Updates the ball's position based on its velocity. */
    public void move() {
        this.x += dx;
        this.y += dy;
    }
    
    /** Makes the ball bounce off a surface by reversing its Y velocity. */
    public void bounceY() {
        this.dy = -dy;
    }
    
    /** Makes the ball bounce off a surface by reversing its X velocity. */
    public void bounceX() {
        this.dx = -dx;
    }
    
    /** Sets the ball's direction based on an angle. */
    public void setDirection(double angle) {
        this.dx = speed * Math.sin(angle);
        this.dy = -speed * Math.cos(angle);
    }
    
    /** Checks if the ball intersects with another object. */
    public boolean intersects(GameObject other) {
        // Calculate the distance between the centers of the ball and the other object
        double dx = this.x - other.getX();
        double dy = this.y - other.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // If the distance is less than the sum of the radii, they intersect
        return distance < (this.radius + other.getWidth()/2);
    }
    
    /** Gets the X coordinate of the ball's center. */
    public double getX() {
        return x;
    }
    
    /** Gets the Y coordinate of the ball's center. */
    public double getY() {
        return y;
    }
    
    /** Gets the radius of the ball. */
    public int getRadius() {
        return radius;
    }
}