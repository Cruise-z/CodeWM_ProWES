/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball (diameter) */
    private int size;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /** Speed of the ball */
    private double speed;
    
    /**
     * Constructor to initialize the ball with given parameters.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param size   size of the ball (diameter)
     * @param speed  speed of the ball
     */
    public Ball(double x, double y, int size, double speed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Move the ball according to its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Check if the ball intersects with another object (like paddle or brick).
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
               this.x + this.size > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + this.size > other.getY();
    }
    
    /**
     * Get the current X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Get the current Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Get the size of the ball.
     *
     * @return size
     */
    public int getSize() {
        return this.size;
    }
    
    /**
     * Get the horizontal velocity of the ball.
     *
     * @return horizontal velocity
     */
    public double getDX() {
        return this.dx;
    }
    
    /**
     * Get the vertical velocity of the ball.
     *
     * @return vertical velocity
     */
    public double getDY() {
        return this.dy;
    }
    
    /**
     * Get the speed of the ball.
     *
     * @return speed
     */
    public double getSpeed() {
        return this.speed;
    }
    
    /**
     * Set the X coordinate of the ball.
     *
     * @param x the new X coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Set the Y coordinate of the ball.
     *
     * @param y the new Y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Set the horizontal velocity of the ball.
     *
     * @param dx the new horizontal velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Set the vertical velocity of the ball.
     *
     * @param dy the new vertical velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}