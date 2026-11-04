/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** X velocity of the ball. */
    private int velocityX;
    
    /** Y velocity of the ball. */
    private int velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default constructor initializes the ball at the center with zero velocity. */
    public Ball() {
        this.x = 0;
        this.y = 0;
        this.velocityX = 0;
        this.velocityY = 0;
    }
    
    /**
     * Constructs a new Ball at the specified position with the given speed.
     *
     * @param x X coordinate of the ball's initial position
     * @param y Y coordinate of the ball's initial position
     * @param speed Initial speed of the ball
     */
    public Ball(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = speed;
    }
    
    /**
     * Moves the ball according to its velocity.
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
     * Checks if the ball intersects with another object (e.g., paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the rectangle to the ball's center
        int closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        int distanceX = this.x - closestX;
        int distanceY = this.y - closestY;
        
        // If the distance is less than the ball's radius, they are intersecting
        return (distanceX * distanceX + distanceY * distanceY) < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return The X coordinate of the ball
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return The Y coordinate of the ball
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return The radius of the ball
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}