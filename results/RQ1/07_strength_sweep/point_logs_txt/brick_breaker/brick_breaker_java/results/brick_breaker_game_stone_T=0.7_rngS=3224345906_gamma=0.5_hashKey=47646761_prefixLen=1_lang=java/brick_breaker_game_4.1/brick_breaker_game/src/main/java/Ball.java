/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Velocity in X direction */
    private double velocityX;
    
    /** Velocity in Y direction */
    private double velocityY;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Speed multiplier for the ball */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Bounces the ball horizontally (reverses X velocity).
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Bounces the ball vertically (reverses Y velocity).
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Resets the ball to the center of the screen.
     */
    public void reset() {
        x = 400; // Assuming window width is 800
        y = 300; // Assuming window height is 600
        velocityX = SPEED;
        velocityY = -SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Gets the X coordinate of the ball.
     * 
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     * 
     * @return the Y coordinate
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
        return RADIUS;
    }
}