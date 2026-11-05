/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 * The ball moves according to its velocity and can bounce off walls, paddle, and bricks.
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
    
    /** Initial speed of the ball. */
    private static final int INITIAL_BALL_SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, int speed) {
        this.x = x;
        this.y = y;
        // Initialize ball with a random direction (for simplicity, we'll start with a fixed direction)
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
     * @param axis the axis along which to bounce ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            dx = -dx;
        } else if ("y".equals(axis)) {
            dy = -dy;
        }
    }
    
    /**
     * Resets the ball to the center of the screen.
     * 
     * @param x new x coordinate
     * @param y new y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity to initial values
        this.dx = INITIAL_BALL_SPEED;
        this.dy = -INITIAL_BALL_SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the distance between ball center and object center
        double centerX = other.getX() + other.getWidth() / 2.0;
        double centerY = other.getY() + other.getHeight() / 2.0;
        
        double distanceX = Math.abs(x - centerX);
        double distanceY = Math.abs(y - centerY);
        
        // Check if the ball is close enough to intersect
        if (distanceX > (other.getWidth() / 2.0 + BALL_RADIUS) || 
            distanceY > (other.getHeight() / 2.0 + BALL_RADIUS)) {
            return false;
        }
        
        // If we reach here, there's an intersection
        return true;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return ball radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}