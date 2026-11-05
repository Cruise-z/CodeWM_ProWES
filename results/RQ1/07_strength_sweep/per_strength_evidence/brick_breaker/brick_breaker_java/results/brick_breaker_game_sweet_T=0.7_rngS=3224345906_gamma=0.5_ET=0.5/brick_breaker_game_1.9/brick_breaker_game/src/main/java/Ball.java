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
        // Initialize ball with a random direction (for demo purposes)
        this.vx = speed;
        this.vy = -speed;
    }
    
    /** Move the ball based on its velocity */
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
    
    /** Reset the ball position to the center of the game area */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity to initial speed but in opposite direction
        this.vx = Math.abs(this.vx);
        this.vy = -Math.abs(this.vy);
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
    
    /** Check if the ball collides with another object (rectangle) */
    public boolean collidesWith(GameObject other) {
        // Simple circle-rectangle collision detection
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
}