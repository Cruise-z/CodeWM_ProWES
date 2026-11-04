/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default speed.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this(x, y, DEFAULT_SPEED);
    }
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with specified speed.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed; // Start moving upwards
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Changes the ball's horizontal velocity direction.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     */
    public void bounceY() {
        dy = -dy;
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
        
        // Calculate the closest point on the object to the ball
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the ball's radius, they intersect
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Resets the ball to the specified position.
     *
     * @param x the x coordinate to reset to
     * @param y the y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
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
     * Gets the width of the ball (diameter).
     *
     * @return the width
     */
    public int getWidth() {
        return BALL_RADIUS * 2;
    }
    
    /**
     * Gets the height of the ball (diameter).
     *
     * @return the height
     */
    public int getHeight() {
        return BALL_RADIUS * 2;
    }
}