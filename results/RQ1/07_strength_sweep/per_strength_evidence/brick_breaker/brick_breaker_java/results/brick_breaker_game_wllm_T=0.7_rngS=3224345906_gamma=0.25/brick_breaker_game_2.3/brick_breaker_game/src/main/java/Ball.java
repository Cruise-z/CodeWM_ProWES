/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 20;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x Initial X coordinate of the ball
     * @param y Initial Y coordinate of the ball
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
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Bounces the ball off a vertical surface (e.g., left or right wall).
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Resets the ball's position to the center of the game area.
     */
    public void resetPosition() {
        this.x = 400; // Assuming game width is 800
        this.y = 300; // Assuming game height is 600
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
    }
    
    /**
     * Sets the direction of the ball.
     *
     * @param dx Horizontal direction (-1 for left, 0 for center, 1 for right)
     * @param dy Vertical direction (-1 for up, 1 for down)
     */
    public void setDirection(int dx, int dy) {
        this.dx = dx * DEFAULT_SPEED;
        this.dy = dy * DEFAULT_SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (SIZE / 2) * (SIZE / 2);
    }
    
    /**
     * Gets the current X coordinate of the ball.
     *
     * @return X coordinate of the ball
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current Y coordinate of the ball.
     *
     * @return Y coordinate of the ball
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return Size of the ball
     */
    public int getSize() {
        return SIZE;
    }
}