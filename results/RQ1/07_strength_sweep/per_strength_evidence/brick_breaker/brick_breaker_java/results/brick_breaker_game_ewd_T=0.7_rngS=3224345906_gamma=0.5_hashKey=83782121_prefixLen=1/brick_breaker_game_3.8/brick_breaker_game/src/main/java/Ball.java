/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and bouncing mechanics.
 */
public class Ball {
    /** The x-coordinate of the ball's center. */
    private double x;
    
    /** The y-coordinate of the ball's center. */
    private double y;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The speed of the ball. */
    private double speed;
    
    /** The horizontal velocity of the ball. */
    private double dx;
    
    /** The vertical velocity of the ball. */
    private double dy;
    
    /** The default ball radius. */
    private static final int DEFAULT_RADIUS = 10;
    
    /** The default ball speed. */
    private static final double DEFAULT_SPEED = 2.0;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x      the initial x-coordinate of the ball
     * @param y      the initial y-coordinate of the ball
     * @param radius the radius of the ball
     * @param speed  the speed of the ball
     */
    public Ball(int x, int y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speed = speed;
        // Initialize velocity with random direction
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Handles bouncing off walls and ceiling.
     * Changes the ball's direction when it hits the boundaries.
     */
    public void bounce() {
        // Bounce off left and right walls
        if (x - radius <= 0 || x + radius >= 600) {
            dx = -dx;
        }
        
        // Bounce off top wall
        if (y - radius <= 0) {
            dy = -dy;
        }
        
        // Ball goes below the paddle - game over condition
        if (y + radius > 600) {
            // Reset ball position for demonstration
            x = 300;
            y = 300;
            dx = speed;
            dy = -speed;
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Simple circle-rectangle intersection check
            double closestX = Math.max(brick.getX(), Math.min(x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(y, brick.getY() + brick.getHeight()));
            
            double distanceX = x - closestX;
            double distanceY = y - closestY;
            
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared < (radius * radius);
        }
        return false;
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