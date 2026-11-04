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
    private double vx;
    
    /** Y velocity of the ball */
    private double vy;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Constructor to initialize the ball at the specified position with initial speed */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize ball with random direction but moving upwards
        this.vx = speed * (Math.random() > 0.5 ? 1 : -1);
        this.vy = -speed;
    }
    
    /** Move the ball based on its current velocity */
    public void move() {
        this.x += this.vx;
        this.y += this.vy;
    }
    
    /** Bounce the ball horizontally (change x velocity) */
    public void bounceX() {
        this.vx = -this.vx;
    }
    
    /** Bounce the ball vertically (change y velocity) */
    public void bounceY() {
        this.vy = -this.vy;
    }
    
    /** Reset the ball position to the specified coordinates */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity to initial state
        this.vx = 3.0 * (Math.random() > 0.5 ? 1 : -1);
        this.vy = -3.0;
    }
    
    /** Get the X coordinate of the ball */
    public double getX() {
        return this.x;
    }
    
    /** Get the Y coordinate of the ball */
    public double getY() {
        return this.y;
    }
    
    /** Get the radius of the ball */
    public int getRadius() {
        return BALL_RADIUS;
    }
    
    /** Check if the ball collides with another object (brick or paddle) */
    public boolean collidesWith(GameObject other) {
        // Calculate the distance between the centers of the ball and the other object
        double dx = this.x - other.getX();
        double dy = this.y - other.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Collision occurs if the distance is less than the sum of radii
        return distance < (BALL_RADIUS + other.getWidth() / 2);
    }
}