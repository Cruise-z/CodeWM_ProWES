/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Diameter of the ball */
    private int diameter;
    
    /** Horizontal speed of the ball */
    private double speedX;
    
    /** Vertical speed of the ball */
    private double speedY;
    
    /** Radius of the ball */
    private double radius;
    
    /**
     * Constructor to initialize the ball with given parameters.
     *
     * @param x         initial x coordinate
     * @param y         initial y coordinate
     * @param diameter  diameter of the ball
     * @param initialSpeed initial speed of the ball
     */
    public Ball(double x, double y, int diameter, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.diameter = diameter;
        this.radius = diameter / 2.0;
        // Initialize with a random direction (up and away from paddle)
        this.speedX = initialSpeed * (Math.random() > 0.5 ? 1 : -1);
        this.speedY = -initialSpeed;
    }
    
    /**
     * Move the ball according to its current speed.
     * This method should be called in the game loop to update ball position.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }
    
    /**
     * Bounce the ball off a surface.
     * 
     * @param horizontal true if bouncing off a vertical surface (left/right wall)
     *                   false if bouncing off a horizontal surface (top/bottom wall or paddle)
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            speedX = -speedX; // Reverse horizontal direction
        } else {
            speedY = -speedY; // Reverse vertical direction
        }
    }
    
    /**
     * Check if the ball intersects with another object (paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the closest point on the object to the ball
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate distance between ball center and closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // Calculate the distance squared (avoiding sqrt for performance)
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        // Check if distance is less than or equal to radius
        return distanceSquared <= (radius * radius);
    }
    
    /**
     * Get the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the diameter of the ball.
     *
     * @return diameter
     */
    public int getDiameter() {
        return diameter;
    }
    
    /**
     * Get the radius of the ball.
     *
     * @return radius
     */
    public double getRadius() {
        return radius;
    }
}