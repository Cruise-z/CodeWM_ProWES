/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 10;
    
    /** Speed of the ball. */
    private static final double SPEED = 3.0;
    
    /** Current horizontal velocity of the ball. */
    private double velocityX;
    
    /** Current vertical velocity of the ball. */
    private double velocityY;
    
    /** Default x velocity when ball is initialized. */
    private static final double DEFAULT_VELOCITY_X = SPEED;
    
    /** Default y velocity when ball is initialized. */
    private static final double DEFAULT_VELOCITY_Y = -SPEED;
    
    /**
     * Constructs a new Ball at the specified position with default velocity.
     *
     * @param x the x coordinate of the ball's center
     * @param y the y coordinate of the ball's center
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_VELOCITY_X;
        this.velocityY = DEFAULT_VELOCITY_Y;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     * In a real game, this would be called every frame.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Changes the ball's horizontal velocity direction.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Sets the ball's horizontal velocity direction.
     * 
     * @param direction the new horizontal velocity direction (-1.0 to 1.0)
     */
    public void setDirection(double direction) {
        // Normalize direction to be within [-1.0, 1.0]
        direction = Math.max(-1.0, Math.min(1.0, direction));
        // Adjust velocityX based on direction (assuming max speed)
        this.velocityX = direction * SPEED;
    }
    
    /**
     * Gets the x coordinate of the ball's center.
     *
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball's center.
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
     * Checks if the ball intersects with another object (paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the rectangle to the ball's center
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // If the distance is less than the ball's radius, they are colliding
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (SIZE / 2.0) * (SIZE / 2.0);
    }
}