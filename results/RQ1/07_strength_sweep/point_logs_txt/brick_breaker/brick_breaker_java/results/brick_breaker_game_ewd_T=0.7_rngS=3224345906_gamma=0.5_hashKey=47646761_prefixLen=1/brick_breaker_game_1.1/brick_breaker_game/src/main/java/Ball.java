/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /** Speed of the ball */
    private final double speed;
    
    /**
     * Constructor to initialize the ball at the specified position with given speed.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     * @param speed the speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (normalized)
        this.dx = speed * 0.707; // ~cos(45°)
        this.dy = -speed * 0.707; // ~sin(45°), moving upward
    }
    
    /**
     * Updates the ball position based on its velocity.
     */
    public void move() {
        this.x += dx;
        this.y += dy;
    }
    
    /**
     * Makes the ball bounce off a surface in the X direction.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Makes the ball bounce off a surface in the Y direction.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Sets the angle of the ball's trajectory.
     * 
     * @param angle the angle in radians
     */
    public void setAngle(double angle) {
        // Normalize the angle to prevent extreme angles
        double normalizedAngle = Math.max(-Math.PI/3, Math.min(Math.PI/3, angle));
        this.dx = speed * Math.cos(normalizedAngle);
        this.dy = -speed * Math.sin(normalizedAngle);
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection check
        return this.x < other.getX() + other.getWidth() &&
               this.x + SIZE > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + SIZE > other.getY();
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public double getDy() {
        return dy;
    }
}