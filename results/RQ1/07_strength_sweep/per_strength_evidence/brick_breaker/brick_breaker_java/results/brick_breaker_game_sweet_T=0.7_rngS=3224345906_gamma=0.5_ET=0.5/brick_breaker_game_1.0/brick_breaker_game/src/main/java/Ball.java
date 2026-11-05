/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Constructor to initialize the ball at the specified position with initial speed */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize ball with random direction but moving upwards
        this.dx = speed * (Math.random() > 0.5 ? 1 : -1);
        this.dy = -speed;
    }
    
    /** Move the ball based on its current velocity */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /** Bounce the ball horizontally */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /** Bounce the ball vertically */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /** Reset the ball position to the center of the screen */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity with random direction
        this.dx = 3.0 * (Math.random() > 0.5 ? 1 : -1);
        this.dy = -3.0;
    }
    
    /** Get the X coordinate of the ball */
    public double getX() {
        return x;
    }
    
    /** Get the Y coordinate of the ball */
    public double getY() {
        return y;
    }
    
    /** Get the radius of the ball */
    public int getRadius() {
        return RADIUS;
    }
    
    /** Check if the ball intersects with another object (brick or paddle) */
    public boolean intersects(GameObject other) {
        // Calculate distance between centers
        double dx = this.x - other.getX();
        double dy = this.y - other.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if distance is less than sum of radii
        return distance < (RADIUS + other.getWidth() / 2);
    }
}