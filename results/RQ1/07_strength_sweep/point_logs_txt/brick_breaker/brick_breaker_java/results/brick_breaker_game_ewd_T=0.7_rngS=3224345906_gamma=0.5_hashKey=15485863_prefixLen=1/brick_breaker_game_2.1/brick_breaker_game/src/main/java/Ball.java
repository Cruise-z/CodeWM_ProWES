/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 * The ball moves and bounces off walls, paddle, and bricks.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double xPosition;
    
    /** The y-coordinate of the ball's position. */
    private double yPosition;
    
    /** The x-component of the ball's velocity. */
    private double xVelocity;
    
    /** The y-component of the ball's velocity. */
    private double yVelocity;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The speed at which the ball moves. */
    private double speed;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.xPosition = 0.0;
        this.yPosition = 0.0;
        this.xVelocity = 2.0;
        this.yVelocity = -2.0;
        this.radius = 5.0;
        this.speed = 2.0;
    }

    /**
     * Moves the ball according to its velocity.
     * Updates the ball's position based on its current velocity.
     */
    public void move() {
        this.xPosition += this.xVelocity;
        this.yPosition += this.yVelocity;
    }

    /**
     * Handles bouncing behavior when the ball hits surfaces.
     * Reverses the appropriate velocity component to simulate bouncing.
     */
    public void bounce() {
        // Bounce off the top wall
        if (yPosition - radius <= 0) {
            yVelocity = Math.abs(yVelocity);
        }
        
        // Bounce off the left wall
        if (xPosition - radius <= 0) {
            xVelocity = Math.abs(xVelocity);
        }
        
        // Bounce off the right wall
        if (xPosition + radius >= 800) { // Assuming screen width is 800
            xVelocity = -Math.abs(xVelocity);
        }
    }

    // Getters and setters for the ball properties
    
    /**
     * Gets the x-coordinate of the ball's position.
     *
     * @return the x-coordinate of the ball's position
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Sets the x-coordinate of the ball's position.
     *
     * @param xPosition the new x-coordinate of the ball's position
     */
    public void setXPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    /**
     * Gets the y-coordinate of the ball's position.
     *
     * @return the y-coordinate of the ball's position
     */
    public double getYPosition() {
        return yPosition;
    }

    /**
     * Sets the y-coordinate of the ball's position.
     *
     * @param yPosition the new y-coordinate of the ball's position
     */
    public void setYPosition(double yPosition) {
        this.yPosition = yPosition;
    }

    /**
     * Gets the x-component of the ball's velocity.
     *
     * @return the x-component of the ball's velocity
     */
    public double getXVelocity() {
        return xVelocity;
    }

    /**
     * Sets the x-component of the ball's velocity.
     *
     * @param xVelocity the new x-component of the ball's velocity
     */
    public void setXVelocity(double xVelocity) {
        this.xVelocity = xVelocity;
    }

    /**
     * Gets the y-component of the ball's velocity.
     *
     * @return the y-component of the ball's velocity
     */
    public double getYVelocity() {
        return yVelocity;
    }

    /**
     * Sets the y-component of the ball's velocity.
     *
     * @param yVelocity the new y-component of the ball's velocity
     */
    public void setYVelocity(double yVelocity) {
        this.yVelocity = yVelocity;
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
     * Sets the radius of the ball.
     *
     * @param radius the new radius of the ball
     */
    public void setRadius(double radius) {
        this.radius = radius;
    }

    /**
     * Gets the speed of the ball.
     *
     * @return the speed of the ball
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed of the ball.
     *
     * @param speed the new speed of the ball
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }
}