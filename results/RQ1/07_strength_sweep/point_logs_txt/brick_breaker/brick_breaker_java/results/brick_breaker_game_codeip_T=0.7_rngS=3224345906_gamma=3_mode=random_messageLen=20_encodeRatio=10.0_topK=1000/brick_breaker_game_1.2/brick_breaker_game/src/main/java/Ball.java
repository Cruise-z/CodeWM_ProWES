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
    private static final int BALL_RADIUS = 10;
    
    /** Speed of the ball */
    private double speed;
    
    /**
     * Constructor to initialize the ball at a given position with a specified speed.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (e.g., moving upward and to the right)
        this.dx = speed * 0.707; // cos(45°)
        this.dy = -speed * 0.707; // sin(45°)
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing appropriate velocities.
     */
    public void bounce() {
        // Reverse the vertical velocity to simulate a bounce
        dy = -dy;
    }
    
    /**
     * Checks if the ball intersects with another object (e.g., paddle or brick).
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
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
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
     * Sets the x coordinate of the ball.
     * 
     * @param x new x coordinate
     */
    public void setX(double x) {
        this.x = x;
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
     * Sets the y coordinate of the ball.
     * 
     * @param y new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Gets the speed of the ball.
     * 
     * @return speed
     */
    public double getSpeed() {
        return speed;
    }
    
    /**
     * Sets the speed of the ball.
     * 
     * @param speed new speed
     */
    public void setSpeed(double speed) {
        this.speed = speed;
        // Maintain the same direction but with new speed
        double magnitude = Math.sqrt(dx * dx + dy * dy);
        if (magnitude > 0) {
            dx = (dx / magnitude) * speed;
            dy = (dy / magnitude) * speed;
        }
    }
    
    /**
     * Gets the width of the ball (diameter).
     * 
     * @return diameter of the ball
     */
    public int getWidth() {
        return BALL_RADIUS * 2;
    }
    
    /**
     * Gets the height of the ball (diameter).
     * 
     * @return diameter of the ball
     */
    public int getHeight() {
        return BALL_RADIUS * 2;
    }
}