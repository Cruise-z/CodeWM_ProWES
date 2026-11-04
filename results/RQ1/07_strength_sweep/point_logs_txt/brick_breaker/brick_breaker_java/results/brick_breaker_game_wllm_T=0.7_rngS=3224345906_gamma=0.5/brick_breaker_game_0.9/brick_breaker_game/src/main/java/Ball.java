/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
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
    
    /** Constructor to initialize the ball at the specified position with initial velocity */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed; // Start moving upwards
    }
    
    /**
     * Move the ball based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounce the ball off a surface.
     * This method reverses the appropriate velocity component(s).
     */
    public void bounce() {
        this.dy = -this.dy;
    }
    
    /**
     * Check if the ball collides with another object.
     * 
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(GameObject other) {
        // Simple circle-rectangle collision detection
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Get the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the x velocity of the ball.
     *
     * @return the x velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Get the y velocity of the ball.
     *
     * @return the y velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Set the x coordinate of the ball.
     *
     * @param x the new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Set the y coordinate of the ball.
     *
     * @param y the new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Set the x velocity of the ball.
     *
     * @param dx the new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Set the y velocity of the ball.
     *
     * @param dy the new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}