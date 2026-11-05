/**
 * Ball class represents the ball that bounces around the screen.
 * The ball moves and bounces off walls, paddle, and bricks.
 */
public class Ball {
    
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private final int radius;
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Initial speed of the ball. */
    private static final double BALL_SPEED = 3.0;
    
    /**
     * Constructs a new Ball with the specified position and radius.
     *
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param radius the radius of the ball
     * @param speed  the initial speed of the ball
     */
    public Ball(double x, double y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = speed;
        this.dy = -speed; // Start moving upward
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball horizontally (changes horizontal direction).
     */
    public void bounceHorizontal() {
        this.dx = -this.dx;
    }
    
    /**
     * Bounces the ball vertically (changes vertical direction).
     */
    public void bounceVertical() {
        this.dy = -this.dy;
    }
    
    /**
     * Resets the ball to the center of the screen.
     */
    public void resetPosition() {
        this.x = 0; // Placeholder - in a real implementation this would be the center
        this.y = 0; // Placeholder - in a real implementation this would be the center
        this.dx = BALL_SPEED;
        this.dy = -BALL_SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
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
}