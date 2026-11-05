/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity in X direction. */
    private double velocityX;
    
    /** Velocity in Y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int BALL_SPEED = 3;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = BALL_SPEED;
        this.velocityY = -BALL_SPEED;
    }

    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Bounces the ball in the X direction.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }

    /**
     * Bounces the ball in the Y direction.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Checks if the ball intersects with another object (paddle or brick).
     * This is a simple circle-rectangle intersection test.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Check if ball is within paddle's vertical bounds
            if (this.y + BALL_RADIUS >= paddle.getY() && 
                this.y - BALL_RADIUS <= paddle.getY() + paddle.getHeight()) {
                // Check if ball is within paddle's horizontal bounds
                if (this.x + BALL_RADIUS >= paddle.getX() && 
                    this.x - BALL_RADIUS <= paddle.getX() + paddle.getWidth()) {
                    return true;
                }
            }
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Calculate the closest point on the brick to the ball
            double closestX = Math.max(brick.getX(), Math.min(this.x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(this.y, brick.getY() + brick.getHeight()));
            
            // Calculate distance between ball center and closest point
            double distanceX = this.x - closestX;
            double distanceY = this.y - closestY;
            
            // Check if distance is less than or equal to ball radius
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared <= (BALL_RADIUS * BALL_RADIUS);
        }
        return false;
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