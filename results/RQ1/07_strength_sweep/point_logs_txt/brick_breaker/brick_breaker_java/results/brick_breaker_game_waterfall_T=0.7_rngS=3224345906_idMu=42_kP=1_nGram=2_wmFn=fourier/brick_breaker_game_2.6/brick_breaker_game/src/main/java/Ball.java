/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Velocity of the ball in the x direction. */
    private double velocityX;
    
    /** Velocity of the ball in the y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Constructor initializes the ball at the specified position with initial speed. */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize ball with a random direction but always moving upwards
        this.velocityX = speed * (Math.random() > 0.5 ? 1 : -1);
        this.velocityY = -speed;
    }
    
    /** 
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /** 
     * Bounces the ball off a surface.
     * 
     * @param axis the axis along which to bounce ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            velocityX = -velocityX;
        } else if ("y".equals(axis)) {
            velocityY = -velocityY;
        }
    }
    
    /** 
     * Checks if the ball intersects with another object (like paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the distance between the centers of the ball and the other object
        double centerX = x;
        double centerY = y;
        double otherCenterX = other.getX() + other.getWidth() / 2.0;
        double otherCenterY = other.getY() + other.getHeight() / 2.0;
        
        double dx = centerX - otherCenterX;
        double dy = centerY - otherCenterY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if the distance is less than the sum of the radii
        return distance < (BALL_RADIUS + Math.max(other.getWidth(), other.getHeight()) / 2.0);
    }
    
    /** 
     * Gets the x coordinate of the ball.
     * 
     * @return x coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /** 
     * Gets the y coordinate of the ball.
     * 
     * @return y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /** 
     * Gets the radius of the ball.
     * 
     * @return radius of the ball
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}