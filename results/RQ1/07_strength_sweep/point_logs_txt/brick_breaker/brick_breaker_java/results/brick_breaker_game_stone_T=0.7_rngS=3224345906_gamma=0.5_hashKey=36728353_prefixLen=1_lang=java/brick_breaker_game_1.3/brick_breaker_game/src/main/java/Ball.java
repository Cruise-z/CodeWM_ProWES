/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Radius of the ball */
    private int radius;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param radius radius of the ball
     * @param dx     initial x velocity
     * @param dy     initial y velocity
     */
    public Ball(int x, int y, int radius, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position for the next frame.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball horizontally (reverses x velocity).
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Bounces the ball vertically (reverses y velocity).
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx new x velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     *
     * @param dy new y velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return radius;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     * Uses simple circle-rectangle intersection detection.
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Find the closest point to the circle within the rectangle
        int closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the circle's center and this closest point
        int distanceX = x - closestX;
        int distanceY = y - closestY;
        
        // If the distance is less than the radius, an intersection occurs
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (radius * radius);
    }
}