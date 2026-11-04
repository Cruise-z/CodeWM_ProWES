/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private int radius;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Speed of the ball. */
    private double speed;
    
    /** Constructor initializes the ball at the specified position with given radius and speed. */
    public Ball(double x, double y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speed = speed;
        // Initialize with a random direction
        this.dx = speed;
        this.dy = -speed;
    }
    
    /** Updates the ball's position based on its velocity. */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /** 
     * Bounces the ball off a surface.
     * @param horizontal true if bouncing horizontally, false if vertical
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            this.dx = -this.dx;
        } else {
            this.dy = -this.dy;
        }
    }
    
    /** 
     * Checks if the ball intersects with another object (paddle or brick).
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the distance between the ball and the other object
        double distX = Math.abs(this.x - (other.getX() + other.getWidth() / 2));
        double distY = Math.abs(this.y - (other.getY() + other.getHeight() / 2));
        
        // If the distance is greater than half the width/height plus the radius, 
        // then the objects are not colliding
        if (distX > (other.getWidth() / 2 + this.radius) || 
            distY > (other.getHeight() / 2 + this.radius)) {
            return false;
        }
        
        // If the distance is less than half the width/height minus the radius,
        // then the objects are intersecting
        if (distX <= (other.getWidth() / 2) || 
            distY <= (other.getHeight() / 2)) {
            return true;
        }
        
        // Otherwise, check the corner distance
        double cornerDistSq = Math.pow(distX - other.getWidth() / 2, 2) + 
                          Math.pow(distY - other.getHeight() / 2, 2);
        
        return cornerDistSq <= (this.radius * this.radius);
    }
    
    /**
     * Gets the X coordinate of the ball's center.
     *
     * @return X coordinate of the ball's center
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball's center.
     *
     * @return Y coordinate of the ball's center
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return Radius of the ball
     */
    public int getRadius() {
        return radius;
    }
}