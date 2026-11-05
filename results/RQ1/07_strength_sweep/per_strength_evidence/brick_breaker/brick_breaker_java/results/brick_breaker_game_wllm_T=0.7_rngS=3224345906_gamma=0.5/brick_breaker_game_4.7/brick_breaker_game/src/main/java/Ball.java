/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Velocity of the ball in the X direction. */
    private double velocityX;
    
    /** Velocity of the ball in the Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Constructor to initialize the ball at the specified position with initial velocity. */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.velocityX = initialSpeed;
        this.velocityY = -initialSpeed; // Start moving upward
    }
    
    /** Updates the ball's position based on its velocity. */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /** Makes the ball bounce off a horizontal surface (like the top or bottom wall). */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /** Makes the ball bounce off a vertical surface (like the left or right wall). */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /** Sets the ball's X velocity. */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /** Sets the ball's Y velocity. */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
    
    /** Gets the current X coordinate of the ball. */
    public double getX() {
        return x;
    }
    
    /** Gets the current Y coordinate of the ball. */
    public double getY() {
        return y;
    }
    
    /** Gets the radius of the ball. */
    public int getRadius() {
        return RADIUS;
    }
    
    /** Resets the ball's position to the center of the game area. */
    public void resetPosition(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = Math.abs(this.velocityX); // Ensure it moves away from the center
        this.velocityY = -Math.abs(this.velocityY); // Ensure it moves upward
    }
    
    /** Checks if the ball intersects with another object (like a paddle or brick). */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        double otherCenterX = other.getX() + other.getWidth() / 2.0;
        double otherCenterY = other.getY() + other.getHeight() / 2.0;
        
        double distanceX = Math.abs(x - otherCenterX);
        double distanceY = Math.abs(y - otherCenterY);
        
        double overlapX = distanceX - (other.getWidth() / 2.0 + RADIUS);
        double overlapY = distanceY - (other.getHeight() / 2.0 + RADIUS);
        
        return !(overlapX > 0 || overlapY > 0);
    }
}