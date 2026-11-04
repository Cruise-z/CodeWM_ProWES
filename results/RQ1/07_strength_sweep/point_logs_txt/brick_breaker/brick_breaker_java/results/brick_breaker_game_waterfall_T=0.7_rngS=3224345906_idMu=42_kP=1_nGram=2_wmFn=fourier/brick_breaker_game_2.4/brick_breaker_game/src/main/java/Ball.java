/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement and bouncing logic.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The velocity of the ball in the x-direction. */
    private double velocityX;
    
    /** The velocity of the ball in the y-direction. */
    private double velocityY;
    
    /** The radius of the ball. */
    private static final int RADIUS = 10;
    
    /** The default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default constructor for Ball class. */
    public Ball() {
        // Initialize ball at the center of the screen
        this.x = 0;
        this.y = 0;
        // Set initial velocity
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off surfaces by reversing its velocity.
     */
    public void bounce() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Checks if the ball intersects with a brick.
     *
     * @param brick the brick to check intersection with
     * @return true if the ball intersects with the brick, false otherwise
     */
    public boolean intersects(Brick brick) {
        // Simple circle-rectangle intersection
        double brickLeft = brick.getX();
        double brickRight = brick.getX() + brick.getWidth();
        double brickTop = brick.getY();
        double brickBottom = brick.getY() + brick.getHeight();
        
        // Find the closest point to the circle within the rectangle
        double closestX = Math.max(brickLeft, Math.min(this.x, brickRight));
        double closestY = Math.max(brickTop, Math.min(this.y, brickBottom));
        
        // Calculate the distance between the circle's center and this closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // If the distance is less than the circle's radius, an intersection occurs
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (RADIUS * RADIUS);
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
        return RADIUS;
    }
}