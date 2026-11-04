/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The x-component of the ball's velocity. */
    private double velocityX;
    
    /** The y-component of the ball's velocity. */
    private double velocityY;
    
    /** The radius of the ball. */
    private static final int RADIUS = 10;
    
    /** The default speed of the ball. */
    private static final int DEFAULT_SPEED = 2;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball at the default position with default velocity.
     */
    public Ball() {
        this.x = 0;
        this.y = 0;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }

    /**
     * Sets the position of the ball.
     *
     * @param x the x-coordinate of the ball's position
     * @param y the y-coordinate of the ball's position
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param velocityX the x-component of the ball's velocity
     * @param velocityY the y-component of the ball's velocity
     */
    public void setVelocity(double velocityX, double velocityY) {
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    /**
     * Gets the x-coordinate of the ball's position.
     *
     * @return the x-coordinate of the ball's position
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball's position.
     *
     * @return the y-coordinate of the ball's position
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return RADIUS;
    }

    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position for the next frame.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     * This method changes the direction of the ball when it hits a wall or object.
     */
    public void bounce() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Checks if the ball intersects with another object.
     * This is a simple circle-rectangle intersection check.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            if (brick.isDestroyed()) {
                return false;
            }
            
            // Calculate the closest point on the brick to the ball
            double closestX = Math.max(brick.getX(), Math.min(this.x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(this.y, brick.getY() + brick.getHeight()));
            
            // Calculate the distance between the ball and this closest point
            double distanceX = this.x - closestX;
            double distanceY = this.y - closestY;
            
            // If the distance is less than the ball's radius, they intersect
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared < (RADIUS * RADIUS);
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            
            // Simple rectangle intersection check
            return this.x + RADIUS > paddle.getX() && 
                   this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   this.y + RADIUS > paddle.getY() && 
                   this.y - RADIUS < paddle.getY() + paddle.getHeight();
        }
        return false;
    }
}