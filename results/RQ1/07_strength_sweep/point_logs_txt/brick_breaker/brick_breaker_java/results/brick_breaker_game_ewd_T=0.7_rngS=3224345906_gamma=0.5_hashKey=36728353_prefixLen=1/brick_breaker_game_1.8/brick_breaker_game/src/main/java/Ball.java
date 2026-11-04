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
     * @param initialSpeed initial speed of the ball
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.vx = initialSpeed;
        this.vy = -initialSpeed; // Start moving upward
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
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Resets the ball's position to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Center of 800px wide window
        this.y = 300; // Center of 600px high window
        this.vx = INITIAL_BALL_SPEED;
        this.vy = -INITIAL_BALL_SPEED;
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