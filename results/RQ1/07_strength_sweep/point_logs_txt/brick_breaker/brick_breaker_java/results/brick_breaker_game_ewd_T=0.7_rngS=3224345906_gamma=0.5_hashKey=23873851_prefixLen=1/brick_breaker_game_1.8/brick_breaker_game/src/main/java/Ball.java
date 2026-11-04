/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Speed of the ball in the x direction. */
    private double speedX;
    
    /** Speed of the ball in the y direction. */
    private double speedY;
    
    /** Minimum x-coordinate where the ball can be positioned. */
    private static final int MIN_X = BALL_RADIUS;
    
    /** Maximum x-coordinate where the ball can be positioned. */
    private static final int MAX_X = 800 - BALL_RADIUS;
    
    /** Minimum y-coordinate where the ball can be positioned. */
    private static final int MIN_Y = BALL_RADIUS;
    
    /** Maximum y-coordinate where the ball can be positioned. */
    private static final int MAX_Y = 600 - BALL_RADIUS;

    /**
     * Constructor for the Ball class.
     *
     * @param x initial x-coordinate of the ball
     * @param y initial y-coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.speedX = 3.0;
        this.speedY = -3.0;
    }

    /**
     * Moves the ball based on its current position and speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Bounces the ball off a surface.
     * 
     * @param axis the axis to bounce on ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            this.speedX = -this.speedX;
        } else if ("y".equals(axis)) {
            this.speedY = -this.speedY;
        }
    }

    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }

    /**
     * Resets the ball to its starting position.
     */
    public void reset() {
        this.x = 400.0;
        this.y = 300.0;
        this.speedX = 3.0;
        this.speedY = -3.0;
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}