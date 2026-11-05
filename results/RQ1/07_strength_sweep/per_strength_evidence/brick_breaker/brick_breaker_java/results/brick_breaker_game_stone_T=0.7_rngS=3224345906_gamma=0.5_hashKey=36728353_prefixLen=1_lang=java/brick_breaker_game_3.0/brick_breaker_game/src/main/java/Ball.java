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
    private int radius;
    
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
     * Moves the ball according to its current velocity.
     * Updates the ball's x and y coordinates.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off a horizontal surface (like the top or bottom wall).
     * Reverses the vertical component of the ball's velocity.
     */
    public void bounceVertical() {
        dy = -dy;
    }
    
    /**
     * Makes the ball bounce off a vertical surface (like the left or right wall).
     * Reverses the horizontal component of the ball's velocity.
     */
    public void bounceHorizontal() {
        dx = -dx;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (radius * radius);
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