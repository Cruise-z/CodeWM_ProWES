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
    
    /** Constructor to initialize the ball at the specified position with initial velocity */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with random direction but moving upwards
        this.dx = (Math.random() - 0.5) * speed;
        this.dy = -speed;
    }
    
    /** 
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /** 
     * Changes the ball's direction when it bounces off surfaces.
     * 
     * @param dxChange change in x velocity
     * @param dyChange change in y velocity
     */
    public void bounce(double dxChange, double dyChange) {
        this.dx += dxChange;
        this.dy += dyChange;
    }
    
    /** 
     * Sets the x velocity of the ball.
     * 
     * @param dx the new x velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    
    /** 
     * Sets the y velocity of the ball.
     * 
     * @param dy the new y velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
    }
    
    /** 
     * Gets the X coordinate of the ball.
     * 
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /** 
     * Gets the Y coordinate of the ball.
     * 
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /** 
     * Gets the x velocity of the ball.
     * 
     * @return the x velocity
     */
    public double getDx() {
        return dx;
    }
    
    /** 
     * Gets the y velocity of the ball.
     * 
     * @return the y velocity
     */
    public double getDy() {
        return dy;
    }
    
    /** 
     * Checks if the ball intersects with another object (brick or paddle).
     * 
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the closest point on the object to the ball
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate distance between ball center and closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // Check if the distance is less than the ball radius
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (RADIUS * RADIUS);
    }
}