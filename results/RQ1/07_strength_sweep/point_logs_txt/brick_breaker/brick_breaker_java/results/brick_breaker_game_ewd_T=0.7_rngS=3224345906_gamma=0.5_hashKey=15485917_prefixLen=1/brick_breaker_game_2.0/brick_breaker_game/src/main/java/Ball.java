/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and bouncing mechanics.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity of the ball in the x direction. */
    private double velocityX;
    
    /** Velocity of the ball in the y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;
    
    /**
     * Constructor initializes the ball at the specified position with default velocity.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball according to its current velocity.
     * This method updates the ball's position in the game loop.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing its y velocity.
     */
    public void bounceY() {
        velocityY = -velocityY;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing its x velocity.
     */
    public void bounceX() {
        velocityX = -velocityX;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the rectangle to the ball's center
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the radius, they are colliding
        return (distanceX * distanceX + distanceY * distanceY) < (RADIUS * RADIUS);
    }
    
    /**
     * Resets the ball's position to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Center of the window (800px wide)
        this.y = 300; // Center of the window (600px tall)
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = DEFAULT_SPEED;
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
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return RADIUS;
    }
}