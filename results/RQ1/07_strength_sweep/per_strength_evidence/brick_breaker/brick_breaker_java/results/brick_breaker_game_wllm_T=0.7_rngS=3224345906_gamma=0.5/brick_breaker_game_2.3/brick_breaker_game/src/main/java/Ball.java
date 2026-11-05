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
    
    /** Constructor initializes the ball at the specified position with the given speed. */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with a random angle for the ball's direction
        double angle = Math.random() * Math.PI / 2 + Math.PI / 4; // Random angle between 45 and 135 degrees
        this.velocityX = speed * Math.cos(angle);
        this.velocityY = -speed * Math.sin(angle); // Negative because we want it to go up initially
    }
    
    /** Updates the ball's position based on its velocity. */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /** Changes the ball's horizontal velocity direction. */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /** Changes the ball's vertical velocity direction. */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /** Sets the ball's direction based on the given x and y components. */
    public void setDirection(double xComponent, double yComponent) {
        // Normalize the direction vector
        double length = Math.sqrt(xComponent * xComponent + yComponent * yComponent);
        if (length > 0) {
            velocityX = xComponent / length;
            velocityY = yComponent / length;
        }
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     * This is a simple circle-rectangle intersection check.
     *
     * @param other The object to check intersection with.
     * @return true if the ball intersects with the other object, false otherwise.
     */
    public boolean intersects(GameObject other) {
        // Get the closest point on the rectangle to the center of the ball
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the radius, they are intersecting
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