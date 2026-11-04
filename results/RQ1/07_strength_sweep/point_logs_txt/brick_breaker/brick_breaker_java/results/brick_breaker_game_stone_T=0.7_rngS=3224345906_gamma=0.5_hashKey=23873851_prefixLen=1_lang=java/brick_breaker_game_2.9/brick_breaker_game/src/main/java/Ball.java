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
        // Initialize ball with a random direction (for simplicity, using fixed direction)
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
     * @param axis the axis to bounce on ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            dx = -dx;
        } else if ("y".equals(axis)) {
            dy = -dy;
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simplified collision detection using distance comparison
        double centerX = x;
        double centerY = y;
        double otherCenterX = other.getX() + other.getWidth() / 2.0;
        double otherCenterY = other.getY() + other.getHeight() / 2.0;
        double distanceX = Math.abs(centerX - otherCenterX);
        double distanceY = Math.abs(centerY - otherCenterY);
        double sumOfRadii = BALL_RADIUS + Math.max(other.getWidth(), other.getHeight()) / 2.0;
        
        return distanceX <= sumOfRadii && distanceY <= sumOfRadii;
    }
    
    /**
     * Resets the ball to its initial position.
     *
     * @param x the x coordinate to reset to
     * @param y the y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        // Reset velocity to initial values
        this.dx = Math.abs(dx); // Ensure positive x velocity
        this.dy = -Math.abs(dy); // Ensure negative y velocity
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
     * @return radius of the ball
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}