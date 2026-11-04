/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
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
     * Creates a new Ball instance.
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
     * Moves the ball according to its current velocity.
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += dx;
        this.y += dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * Reverses the appropriate velocity component(s) to simulate bouncing.
     */
    public void bounce() {
        // In a more complex implementation, this might handle different types of bounces
        // For now, we'll just reverse the vertical velocity
        this.dy = -this.dy;
    }
    
    /**
     * Checks if this ball intersects with another object (like a brick or paddle).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        int closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        int distanceX = x - closestX;
        int distanceY = y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared <= (radius * radius);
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
     * Gets the x velocity of the ball.
     * 
     * @return x velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     * 
     * @return y velocity
     */
    public double getDy() {
        return dy;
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
     * Sets the x coordinate of the ball.
     * 
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the ball.
     * 
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}