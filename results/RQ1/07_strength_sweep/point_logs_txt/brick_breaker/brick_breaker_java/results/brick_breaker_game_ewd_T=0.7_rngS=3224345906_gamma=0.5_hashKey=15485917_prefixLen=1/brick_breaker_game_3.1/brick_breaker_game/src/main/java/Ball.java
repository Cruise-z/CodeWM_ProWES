/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double velocityX;
    
    /** Y velocity of the ball. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Speed of the ball. */
    private final double speed;

    /**
     * Constructor initializes the ball at the specified position with the given speed.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     * @param speed the speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (up and slightly to the side)
        this.velocityX = speed * 0.7;
        this.velocityY = -speed;
    }

    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     *
     * @param horizontal true if bouncing horizontally, false if vertically
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            velocityX = -velocityX;
        } else {
            velocityY = -velocityY;
        }
    }
    
    /**
     * Checks if the ball collides with another object.
     *
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(GameObject other) {
        // Simple circle-rectangle collision detection
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (BALL_RADIUS * BALL_RADIUS);
    }
    
    /**
     * Gets the current x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     *
     * @return the y coordinate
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