/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** X velocity of the ball */
    private int dx;
    
    /** Y velocity of the ball */
    private int dy;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final int INITIAL_BALL_SPEED = 3;

    /**
     * Constructor to initialize the ball at a given position with initial speed
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed; // Start moving upwards
    }
    
    /**
     * Moves the ball according to its velocity
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off surfaces
     * @param direction direction to bounce ('horizontal' or 'vertical')
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            this.dx = -this.dx;
        } else if ("vertical".equals(direction)) {
            this.dy = -this.dy;
        }
    }
    
    /**
     * Checks if the ball intersects with another object
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple circle-rectangle intersection
        int closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        int distanceX = this.x - closestX;
        int distanceY = this.y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Gets the x coordinate of the ball
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball
     * @return radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}