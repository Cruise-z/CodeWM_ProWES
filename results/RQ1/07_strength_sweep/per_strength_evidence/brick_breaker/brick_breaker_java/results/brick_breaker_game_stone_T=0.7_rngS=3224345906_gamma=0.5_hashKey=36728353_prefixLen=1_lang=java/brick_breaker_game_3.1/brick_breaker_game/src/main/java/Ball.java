/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing physics of the ball.
 */
public class Ball {
    
    /** X coordinate of the ball's center. */
    private int x;
    
    /** Y coordinate of the ball's center. */
    private int y;
    
    /** Radius of the ball. */
    private int radius;
    
    /** X velocity of the ball. */
    private int dx;
    
    /** Y velocity of the ball. */
    private int dy;
    
    /** Default x velocity of the ball. */
    private static final int DEFAULT_DX = 3;
    
    /** Default y velocity of the ball. */
    private static final int DEFAULT_DY = -3;
    
    /** Default radius of the ball. */
    private static final int DEFAULT_RADIUS = 10;
    
    /**
     * Constructs a new Ball with the specified position and velocity.
     *
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param radius the radius of the ball
     * @param dx     the x velocity of the ball
     * @param dy     the y velocity of the ball
     */
    public Ball(int x, int y, int radius, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Constructs a new Ball with default values.
     */
    public Ball() {
        this.x = 0;
        this.y = 0;
        this.radius = DEFAULT_RADIUS;
        this.dx = DEFAULT_DX;
        this.dy = DEFAULT_DY;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off a horizontal surface by reversing the y velocity.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Bounces the ball off a vertical surface by reversing the x velocity.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        int closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        int distanceX = this.x - closestX;
        int distanceY = this.y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (this.radius * this.radius);
    }
    
    /**
     * Resets the ball to its initial position.
     */
    public void resetPosition() {
        // Assuming initial position is at center of window
        // This would need to be passed in or defined elsewhere in a full implementation
        this.x = 400;  // WINDOW_WIDTH / 2
        this.y = 300;  // WINDOW_HEIGHT / 2
        this.dx = DEFAULT_DX;
        this.dy = DEFAULT_DY;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return this.radius;
    }
}