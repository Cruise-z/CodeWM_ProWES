/**
 * Ball class represents the ball that bounces around the screen.
 * This class handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private final double radius;
    
    /** Horizontal velocity of the ball. */
    private double velocityX;
    
    /** Vertical velocity of the ball. */
    private double velocityY;
    
    /** Initial speed of the ball. */
    private static final double BALL_SPEED = 3.0;
    
    /**
     * Constructs a new Ball with the specified position and radius.
     *
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param radius the radius of the ball
     * @param speed  the initial speed of the ball
     */
    public Ball(double x, double y, double radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.velocityX = speed;
        this.velocityY = -speed; // Start moving upward
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Makes the ball bounce off a horizontal surface (like a wall or paddle).
     */
    public void bounceHorizontal() {
        velocityX = -velocityX;
    }
    
    /**
     * Makes the ball bounce off a vertical surface (like a wall or brick).
     */
    public void bounceVertical() {
        velocityY = -velocityY;
    }
    
    /**
     * Resets the ball to its initial position and velocity.
     */
    public void resetPosition() {
        // Reset to center of the screen
        x = 400; // Assuming window width is 800
        y = 300; // Assuming window height is 600
        
        // Reset velocity
        velocityX = BALL_SPEED;
        velocityY = -BALL_SPEED;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param velocityX the new horizontal velocity
     */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Gets the x coordinate of the ball's center.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball's center.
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
    public double getRadius() {
        return radius;
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // For simplicity, assume other is either a Paddle or Brick
        // We'll use a bounding box intersection test
        double otherLeft = other.getX();
        double otherRight = other.getX() + other.getWidth();
        double otherTop = other.getY();
        double otherBottom = other.getY() + other.getHeight();
        
        double ballLeft = x - radius;
        double ballRight = x + radius;
        double ballTop = y - radius;
        double ballBottom = y + radius;
        
        return ballRight > otherLeft && 
               ballLeft < otherRight && 
               ballBottom > otherTop && 
               ballTop < otherBottom;
    }
}