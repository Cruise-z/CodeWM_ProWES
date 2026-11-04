/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing physics, and collision detection.
 */
public class Ball {
    /** The x-coordinate of the ball's center. */
    private double x;
    
    /** The y-coordinate of the ball's center. */
    private double y;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The horizontal speed of the ball. */
    private double speedX;
    
    /** The vertical speed of the ball. */
    private double speedY;
    
    /** The default ball speed. */
    private static final double DEFAULT_SPEED = 2.0;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x      the initial x-coordinate of the ball
     * @param y      the initial y-coordinate of the ball
     * @param radius the radius of the ball
     * @param speed  the initial speed of the ball
     */
    public Ball(int x, int y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speedX = speed;
        this.speedY = -speed; // Start moving upward
    }
    
    /**
     * Updates the ball's position based on its current speed.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }
    
    /**
     * Changes the ball's horizontal direction.
     */
    public void bounceX() {
        speedX = -speedX;
    }
    
    /**
     * Changes the ball's vertical direction.
     */
    public void bounceY() {
        speedY = -speedY;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the closest point on the rectangle to the ball
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the ball's radius, they are colliding
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (radius * radius);
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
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