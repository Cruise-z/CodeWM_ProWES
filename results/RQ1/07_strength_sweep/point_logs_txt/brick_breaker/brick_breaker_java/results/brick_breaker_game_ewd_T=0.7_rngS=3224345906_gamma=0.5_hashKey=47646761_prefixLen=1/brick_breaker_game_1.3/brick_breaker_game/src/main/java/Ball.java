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
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (for demonstration purposes)
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Updates the ball position based on its velocity.
     * In a real implementation, this would be called every frame.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the horizontal direction of the ball.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Changes the vertical direction of the ball.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Sets the angle of the ball's trajectory.
     * This affects the horizontal velocity component.
     *
     * @param angle the angle factor (between -0.5 and 0.5)
     */
    public void setAngle(double angle) {
        // Normalize the angle to prevent extreme angles
        if (angle > 0.5) angle = 0.5;
        if (angle < -0.5) angle = -0.5;
        
        // Calculate new velocities maintaining constant speed
        double angleFactor = angle * 0.8; // Reduce angle effect to keep speed balanced
        this.dx = angleFactor * this.speed;
        // Ensure vertical speed doesn't become zero
        this.dy = Math.sqrt(this.speed * this.speed - this.dx * this.dx);
        // Keep dy negative to ensure upward movement initially
        this.dy = -Math.abs(this.dy);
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
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return this.y;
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
     * Gets the width of the ball.
     *
     * @return the width (same as size for a square ball)
     */
    public int getWidth() {
        return SIZE;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return the height (same as size for a square ball)
     */
    public int getHeight() {
        return SIZE;
    }
}