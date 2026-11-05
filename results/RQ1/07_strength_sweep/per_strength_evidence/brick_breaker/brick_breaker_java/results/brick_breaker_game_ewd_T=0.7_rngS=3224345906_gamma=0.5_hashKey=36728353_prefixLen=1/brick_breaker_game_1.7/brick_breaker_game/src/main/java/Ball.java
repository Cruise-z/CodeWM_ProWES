/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Radius of the ball */
    private int radius;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;

    /**
     * Constructor to initialize the ball with given parameters.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param radius radius of the ball
     * @param dx     initial x velocity
     * @param dy     initial y velocity
     */
    public Ball(int x, int y, int radius, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Move the ball according to its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Bounce the ball off a surface by reversing its velocity.
     * The direction depends on which surface it hit.
     *
     * @param horizontal whether to reverse horizontal velocity
     * @param vertical whether to reverse vertical velocity
     */
    public void bounce(boolean horizontal, boolean vertical) {
        if (horizontal) {
            dx = -dx;
        }
        if (vertical) {
            dy = -dy;
        }
    }

    /**
     * Check if this ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        int closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        int distanceX = x - closestX;
        int distanceY = y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (radius * radius);
    }

    /**
     * Get the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Get the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Get the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Get the x velocity of the ball.
     *
     * @return x velocity
     */
    public double getDx() {
        return dx;
    }

    /**
     * Get the y velocity of the ball.
     *
     * @return y velocity
     */
    public double getDy() {
        return dy;
    }

    /**
     * Set the x velocity of the ball.
     *
     * @param dx new x velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }

    /**
     * Set the y velocity of the ball.
     *
     * @param dy new y velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
    }

    /**
     * Set the x coordinate of the ball.
     *
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Set the y coordinate of the ball.
     *
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}