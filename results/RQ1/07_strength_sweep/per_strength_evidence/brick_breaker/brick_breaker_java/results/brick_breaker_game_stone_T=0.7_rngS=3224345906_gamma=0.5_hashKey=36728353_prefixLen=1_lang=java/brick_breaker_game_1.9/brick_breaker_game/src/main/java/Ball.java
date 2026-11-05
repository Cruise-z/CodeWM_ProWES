/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double vx;
    
    /** Y velocity of the ball. */
    private double vy;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final double INITIAL_BALL_SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position with initial velocity.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction (angle) to make the game more interesting
        // Using a simple angle for demonstration purposes
        double angle = Math.PI / 4; // 45 degrees
        this.vx = speed * Math.cos(angle);
        this.vy = -speed * Math.sin(angle); // Negative because we want it to go upwards initially
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.vx;
        this.y += this.vy;
    }
    
    /**
     * Changes the ball's horizontal velocity direction (bouncing off walls).
     */
    public void bounceX() {
        this.vx = -this.vx;
    }
    
    /**
     * Changes the ball's vertical velocity direction (bouncing off surfaces).
     */
    public void bounceY() {
        this.vy = -this.vy;
    }
    
    /**
     * Resets the ball to the center of the screen with a new random direction.
     */
    public void resetPosition() {
        this.x = 400; // Center of the screen
        this.y = 300; // Center of the screen
        // Randomize direction slightly for variety
        double angle = Math.random() * Math.PI / 2 + Math.PI / 4; // Between 45 and 135 degrees
        this.vx = INITIAL_BALL_SPEED * Math.cos(angle);
        this.vy = -INITIAL_BALL_SPEED * Math.sin(angle);
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple circle-rectangle intersection
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return ball radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}