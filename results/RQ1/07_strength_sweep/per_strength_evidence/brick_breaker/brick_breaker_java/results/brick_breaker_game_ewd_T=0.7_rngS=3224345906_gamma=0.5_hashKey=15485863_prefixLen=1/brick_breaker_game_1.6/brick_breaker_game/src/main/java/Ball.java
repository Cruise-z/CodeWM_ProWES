/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and collision detection.
 */
public class Ball {
    /** The current x-coordinate of the ball's center. */
    private double x;
    
    /** The current y-coordinate of the ball's center. */
    private double y;
    
    /** The radius of the ball. */
    private final double radius;
    
    /** The horizontal velocity of the ball. */
    private double velocityX;
    
    /** The vertical velocity of the ball. */
    private double velocityY;
    
    /** The default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default properties.
     */
    public Ball() {
        this.radius = 10.0;
        this.x = 400.0; // Default x position (centered horizontally)
        this.y = 300.0; // Default y position (centered vertically)
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }

    /**
     * Moves the ball based on its current velocity.
     * This method updates the ball's position for each frame.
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
        this.velocityX = -this.velocityX;
        this.velocityY = -this.velocityY;
    }

    /**
     * Bounces the ball horizontally (reverses x velocity).
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }

    /**
     * Bounces the ball vertically (reverses y velocity).
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Resets the ball to its initial position and velocity.
     * This is typically called at the start of a new game or when the ball is lost.
     */
    public void resetPosition() {
        this.x = 400.0;
        this.y = 300.0;
    }

    /**
     * Resets the ball's velocity to default values.
     * This ensures the ball moves in the correct direction at the start of the game.
     */
    public void resetVelocity() {
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = -DEFAULT_SPEED;
    }

    /**
     * Checks if the ball is hitting the left wall.
     *
     * @return true if the ball is hitting the left wall, false otherwise
     */
    public boolean isHittingLeftWall() {
        return this.x - this.radius <= 0;
    }

    /**
     * Checks if the ball is hitting the right wall.
     *
     * @return true if the ball is hitting the right wall, false otherwise
     */
    public boolean isHittingRightWall() {
        return this.x + this.radius >= 800; // Assuming screen width is 800
    }

    /**
     * Checks if the ball is hitting the top wall.
     *
     * @return true if the ball is hitting the top wall, false otherwise
     */
    public boolean isHittingTopWall() {
        return this.y - this.radius <= 0;
    }

    /**
     * Checks if the ball is hitting the paddle.
     *
     * @param paddle the paddle to check collision with
     * @return true if the ball is hitting the paddle, false otherwise
     */
    public boolean isHittingPaddle(Paddle paddle) {
        return this.y + this.radius >= paddle.getY() &&
               this.y - this.radius <= paddle.getY() + paddle.getHeight() &&
               this.x >= paddle.getX() &&
               this.x <= paddle.getX() + paddle.getWidth();
    }

    /**
     * Checks if the ball is hitting a brick.
     *
     * @param brick the brick to check collision with
     * @return true if the ball is hitting the brick, false otherwise
     */
    public boolean isHittingBrick(Brick brick) {
        if (brick.isDestroyed()) {
            return false;
        }
        
        // Calculate the closest point on the brick to the ball
        double closestX = Math.max(brick.getX(), Math.min(this.x, brick.getX() + brick.getWidth()));
        double closestY = Math.max(brick.getY(), Math.min(this.y, brick.getY() + brick.getHeight()));
        
        // Calculate distance between ball center and closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // Check if distance is less than or equal to ball radius
        return (distanceX * distanceX + distanceY * distanceY) <= (this.radius * this.radius);
    }

    /**
     * Checks if the ball is out of bounds (below the screen).
     *
     * @return true if the ball is out of bounds, false otherwise
     */
    public boolean isOutOfBounds() {
        return this.y - this.radius > 600; // Assuming screen height is 600
    }

    /**
     * Gets the current x-coordinate of the ball's center.
     *
     * @return the x-coordinate of the ball's center
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the ball's center.
     *
     * @return the y-coordinate of the ball's center
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity of the ball
     */
    public double getVelocityX() {
        return velocityX;
    }

    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity of the ball
     */
    public double getVelocityY() {
        return velocityY;
    }
}