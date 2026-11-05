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
    
    /** Constructor to initialize the ball at the specified position with initial speed */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize ball with random direction but moving upwards
        this.dx = (Math.random() * 2 - 1) * speed; // Random horizontal direction
        this.dy = -speed; // Always move upwards initially
    }
    
    /** 
     * Updates the ball's position based on its velocity.
     * This method would typically be called in the game loop.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /** 
     * Changes the ball's direction when it bounces off surfaces.
     * 
     * @param newDx the new X velocity
     * @param newDy the new Y velocity
     */
    public void bounce(double newDx, double newDy) {
        this.dx = newDx;
        this.dy = newDy;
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
     * Gets the X velocity of the ball.
     * 
     * @return the X velocity
     */
    public double getDx() {
        return dx;
    }
    
    /** 
     * Gets the Y velocity of the ball.
     * 
     * @return the Y velocity
     */
    public double getDy() {
        return dy;
    }
    
    /** 
     * Sets the X velocity of the ball.
     * 
     * @param dx the new X velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    
    /** 
     * Sets the Y velocity of the ball.
     * 
     * @param dy the new Y velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
    }
    
    /** 
     * Checks if the ball intersects with another object (brick or paddle).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection detection
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
}