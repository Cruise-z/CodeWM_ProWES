/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, velocity, and movement logic.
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
    private final int radius = 10;
    
    /** The default speed of the ball. */
    private final int defaultSpeed = 2;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default position and velocity.
     */
    public Ball() {
        this.x = 0;
        this.y = 0;
        this.velocityX = 0;
        this.velocityY = 0;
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
     * Gets the x-component of the ball's velocity.
     *
     * @return the x-component of the ball's velocity
     */
    public double getVelocityX() {
        return velocityX;
    }

    /**
     * Gets the y-component of the ball's velocity.
     *
     * @return the y-component of the ball's velocity
     */
    public double getVelocityY() {
        return velocityY;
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
     * Moves the ball based on its current velocity.
     * This method updates the ball's position for the next frame.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }

    /**
     * Reverses the x-component of the ball's velocity.
     * This method is used when the ball collides with vertical walls.
     */
    public void reverseXVelocity() {
        velocityX = -velocityX;
    }

    /**
     * Reverses the y-component of the ball's velocity.
     * This method is used when the ball collides with horizontal walls or objects.
     */
    public void reverseYVelocity() {
        velocityY = -velocityY;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Checks if the ball collides with another object.
     * This method uses a simple circle-to-rectangle collision detection.
     *
     * @param other the object to check collision with
     * @return true if the ball collides with the other object, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Calculate the closest point on the brick to the ball
            double closestX = Math.max(brick.getX(), Math.min(x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(y, brick.getY() + brick.getHeight()));
            
            // Calculate the distance between the ball's center and this closest point
            double distanceX = x - closestX;
            double distanceY = y - closestY;
            
            // If the distance is less than the ball's radius, there's a collision
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared < (radius * radius);
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Simple rectangle collision detection
            return x + radius > paddle.getX() && 
                   x - radius < paddle.getX() + paddle.getWidth() &&
                   y + radius > paddle.getY() && 
                   y - radius < paddle.getY() + paddle.getHeight();
        }
        return false;
    }
}