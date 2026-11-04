/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement of the ball and its bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity of the ball in the X direction. */
    private double velocityX;
    
    /** Velocity of the ball in the Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 2.0;
    
    /**
     * Constructor to initialize the ball at the specified position with default speed.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this(x, y, DEFAULT_SPEED);
    }
    
    /**
     * Constructor to initialize the ball at the specified position with given speed.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     * @param speed the speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = speed;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
     * @param axis the axis along which to bounce ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            this.velocityX = -this.velocityX;
        } else if ("y".equals(axis)) {
            this.velocityY = -this.velocityY;
        }
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the distance between the centers of the ball and the other object
        double centerX = this.x;
        double centerY = this.y;
        double otherCenterX = other.getX() + other.getWidth() / 2.0;
        double otherCenterY = other.getY() + other.getHeight() / 2.0;
        
        double dx = centerX - otherCenterX;
        double dy = centerY - otherCenterY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if the distance is less than or equal to the sum of radii
        return distance <= (BALL_RADIUS + Math.max(other.getWidth(), other.getHeight()) / 2.0);
    }
    
    /**
     * Resets the ball to the specified position.
     * 
     * @param x the new X coordinate
     * @param y the new Y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = DEFAULT_SPEED;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return this.y;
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