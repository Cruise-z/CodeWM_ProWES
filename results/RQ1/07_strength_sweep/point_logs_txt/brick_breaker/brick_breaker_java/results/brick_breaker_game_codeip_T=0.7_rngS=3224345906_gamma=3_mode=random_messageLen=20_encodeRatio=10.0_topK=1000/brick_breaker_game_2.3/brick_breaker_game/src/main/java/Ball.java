/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Radius of the ball */
    private int radius;
    
    /** Horizontal speed of the ball */
    private int dx;
    
    /** Vertical speed of the ball */
    private int dy;
    
    /** Default speed of the ball */
    private static final int DEFAULT_SPEED = 3;

    /**
     * Constructor to initialize the ball.
     *
     * @param x      X coordinate of the ball
     * @param y      Y coordinate of the ball
     * @param radius Radius of the ball
     */
    public Ball(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = DEFAULT_SPEED;
        this.dy = DEFAULT_SPEED;
    }

    /**
     * Moves the ball according to its current velocity.
     * This method updates the ball's position based on its dx and dy values.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Bounces the ball off a surface.
     * This method reverses the appropriate velocity component(s) to simulate a bounce.
     *
     * @param axis The axis along which to bounce ('x' or 'y')
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            this.dx = -this.dx;
        } else if ("y".equals(axis)) {
            this.dy = -this.dy;
        }
    }

    /**
     * Checks if the ball intersects with another object.
     * This method determines if the ball collides with another rectangular object.
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        int closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        int distanceX = this.x - closestX;
        int distanceY = this.y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (this.radius * this.radius);
    }

    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return Radius
     */
    public int getRadius() {
        return radius;
    }
}