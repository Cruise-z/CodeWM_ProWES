/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private double size;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Default size of the ball. */
    private static final double DEFAULT_SIZE = 10.0;
    
    /** Default horizontal speed of the ball. */
    private static final double DEFAULT_DX = 3.0;
    
    /** Default vertical speed of the ball. */
    private static final double DEFAULT_DY = 3.0;
    
    /**
     * Constructor initializes the ball with given position and velocity.
     *
     * @param x X coordinate of the ball's center
     * @param y Y coordinate of the ball's center
     * @param dx Horizontal velocity
     * @param dy Vertical velocity
     */
    public Ball(double x, double y, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.size = DEFAULT_SIZE;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball according to its current velocity.
     * This method should be called in the game loop to update ball position.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     * This method changes the direction of the ball's movement.
     */
    public void bounce() {
        this.dx = -this.dx;
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball collides with another object (paddle or brick).
     *
     * @param other The object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the object to the ball
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate distance between ball center and closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // Calculate distance squared
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        // Check if distance is less than or equal to ball radius
        return distanceSquared <= (this.size / 2) * (this.size / 2);
    }
    
    /**
     * Gets the X coordinate of the ball's center.
     *
     * @return X coordinate of the ball's center
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball's center.
     *
     * @return Y coordinate of the ball's center
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return Size of the ball
     */
    public double getSize() {
        return this.size;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return Horizontal velocity of the ball
     */
    public double getDX() {
        return this.dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return Vertical velocity of the ball
     */
    public double getDY() {
        return this.dy;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx New horizontal velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy New vertical velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}