/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity in the x direction. */
    private double velocityX;
    
    /** Velocity in the y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = DEFAULT_SPEED;
    }

    /**
     * Moves the ball based on its current position and velocity.
     * This method would typically be called in the game loop.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Bounces the ball off a surface.
     * Reverses the velocity in the specified direction.
     *
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            this.velocityX = -this.velocityX;
        } else if ("y".equals(direction)) {
            this.velocityY = -this.velocityY;
        }
    }

    /**
     * Checks if the ball intersects with another object.
     * Uses a simple circle-rectangle intersection check.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Check if ball is within paddle's bounds
            return (this.x + RADIUS >= paddle.getX() && 
                    this.x - RADIUS <= paddle.getX() + paddle.getWidth() &&
                    this.y + RADIUS >= paddle.getY() && 
                    this.y - RADIUS <= paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Find the closest point to the ball on the brick
            double closestX = Math.max(brick.getX(), Math.min(this.x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(this.y, brick.getY() + brick.getHeight()));
            
            // Calculate the distance between the ball's center and this closest point
            double distanceX = this.x - closestX;
            double distanceY = this.y - closestY;
            
            // If the distance is less than the ball's radius, they are colliding
            return (distanceX * distanceX + distanceY * distanceY) < (RADIUS * RADIUS);
        }
        return false;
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
     * @return radius
     */
    public int getRadius() {
        return RADIUS;
    }
}