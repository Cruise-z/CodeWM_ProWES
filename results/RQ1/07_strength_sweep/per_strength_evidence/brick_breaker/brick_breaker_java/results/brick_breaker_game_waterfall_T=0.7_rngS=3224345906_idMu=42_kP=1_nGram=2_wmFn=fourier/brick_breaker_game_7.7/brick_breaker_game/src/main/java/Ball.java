/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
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
    
    /** Default ball radius. */
    private static final int DEFAULT_RADIUS = 10;
    
    /** Default ball speed. */
    private static final double DEFAULT_SPEED = 3.0;
    
    /**
     * Constructor initializes the ball at the specified position with default radius and speed.
     *
     * @param x initial X coordinate of the ball's center
     * @param y initial Y coordinate of the ball's center
     */
    public Ball(double x, double y) {
        this(x, y, DEFAULT_RADIUS, DEFAULT_SPEED);
    }
    
    /**
     * Constructor initializes the ball at the specified position with custom radius and speed.
     *
     * @param x initial X coordinate of the ball's center
     * @param y initial Y coordinate of the ball's center
     * @param radius radius of the ball
     * @param speed speed of the ball
     */
    public Ball(double x, double y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speed = speed;
        // Set initial direction (moving upwards to the right)
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method should be called every frame to update the ball's position.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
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
     * Checks if the ball intersects with another object (like paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the distance between the centers of the ball and the other object
        double dx = this.x - other.getX();
        double dy = this.y - other.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if the distance is less than the sum of the radii
        return distance < (this.radius + other.getWidth() / 2);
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
     * @return radius of the ball
     */
    public int getRadius() {
        return radius;
    }
}