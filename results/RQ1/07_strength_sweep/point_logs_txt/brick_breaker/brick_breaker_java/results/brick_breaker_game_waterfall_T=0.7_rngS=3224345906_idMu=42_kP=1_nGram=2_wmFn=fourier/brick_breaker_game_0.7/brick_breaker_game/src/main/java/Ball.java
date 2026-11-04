/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the x-coordinate of the ball's center
     * @param y the y-coordinate of the ball's center
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
    }

    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Bounces the ball off a horizontal surface (e.g., top or bottom wall).
     */
    public void bounceX() {
        this.dx = -this.dx;
    }

    /**
     * Bounces the ball off a vertical surface (e.g., side walls).
     */
    public void bounceY() {
        this.dy = -this.dy;
    }

    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the distance between the centers of the ball and the other object
        double distanceX = Math.abs(this.x - (other.getX() + other.getWidth() / 2));
        double distanceY = Math.abs(this.y - (other.getY() + other.getHeight() / 2));
        
        // Calculate the sum of half-widths and half-heights
        double sumOfHalfWidths = RADIUS + other.getWidth() / 2;
        double sumOfHalfHeights = RADIUS + other.getHeight() / 2;
        
        // Check if the distance is less than the sum of half-dimensions
        return distanceX < sumOfHalfWidths && distanceY < sumOfHalfHeights;
    }

    /**
     * Resets the ball to the specified position.
     *
     * @param x the new x-coordinate of the ball's center
     * @param y the new y-coordinate of the ball's center
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
    }

    /**
     * Gets the x-coordinate of the ball's center.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the ball's center.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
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