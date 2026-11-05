/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double vx;
    
    /** Y velocity of the ball. */
    private double vy;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Constructor for the Ball class.
     * 
     * @param x Initial x coordinate of the ball.
     * @param y Initial y coordinate of the ball.
     * @param speed Initial speed of the ball.
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize ball with a random angle and given speed
        double angle = Math.PI / 4; // 45 degrees
        this.vx = speed * Math.cos(angle);
        this.vy = -speed * Math.sin(angle);
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.vx;
        this.y += this.vy;
    }
    
    /**
     * Bounces the ball off a horizontal surface (like ceiling or floor).
     */
    public void bounceX() {
        this.vx = -this.vx;
    }
    
    /**
     * Bounces the ball off a vertical surface (like walls).
     */
    public void bounceY() {
        this.vy = -this.vy;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     * 
     * @param other The object to check intersection with.
     * @return true if the ball intersects with the other object, false otherwise.
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection detection
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Gets the current x coordinate of the ball.
     * 
     * @return The x coordinate of the ball.
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     * 
     * @return The y coordinate of the ball.
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     * 
     * @return The radius of the ball.
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}