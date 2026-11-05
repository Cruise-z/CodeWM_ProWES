/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final double INITIAL_SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed; // Start moving upwards
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method should be called every frame to update the ball's position.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface by reversing its velocity.
     * This method modifies the ball's dx and dy values.
     */
    public void bounce() {
        dy = -dy;
    }
    
    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return RADIUS;
    }
    
    /**
     * Gets the x velocity of the ball.
     *
     * @return x velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     *
     * @return y velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     *
     * @param dy new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}