/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X component of the ball's velocity. */
    private double velocityX;
    
    /** Y component of the ball's velocity. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /**
     * Constructs a new Ball at the specified position with initial velocity.
     *
     * @param x The initial X coordinate of the ball.
     * @param y The initial Y coordinate of the ball.
     * @param speed The initial speed of the ball.
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction (for simplicity, we'll set it to move upward)
        this.velocityX = speed * 0.5; // Slight horizontal component
        this.velocityY = -speed; // Move upward initially
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Changes the ball's horizontal velocity direction.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Sets the ball's direction based on given components.
     *
     * @param xComponent The X component of the new direction.
     * @param yComponent The Y component of the new direction.
     */
    public void setDirection(double xComponent, double yComponent) {
        // Normalize the direction vector
        double magnitude = Math.sqrt(xComponent * xComponent + yComponent * yComponent);
        if (magnitude > 0) {
            velocityX = xComponent / magnitude * Math.abs(velocityX + velocityY) / 2;
            velocityY = yComponent / magnitude * Math.abs(velocityX + velocityY) / 2;
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other The object to check intersection with.
     * @return true if the ball intersects with the other object, false otherwise.
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Gets the current X coordinate of the ball.
     *
     * @return The X coordinate of the ball.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the ball.
     *
     * @return The Y coordinate of the ball.
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return The radius of the ball.
     */
    public int getRadius() {
        return RADIUS;
    }
}