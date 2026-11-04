/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 * It handles the movement and bouncing behavior of the ball.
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
        this.xPosition = 400.0;  // Center of the screen
        this.yPosition = 300.0;  // Center of the screen
        this.xVelocity = 2.0;    // Initial horizontal velocity
        this.yVelocity = -2.0;   // Initial vertical velocity (upwards)
        this.radius = 10.0;
        this.speed = 5.0;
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
     * Handles bouncing behavior when the ball hits walls or objects.
     * Reverses the appropriate velocity component to simulate bouncing.
     */
    public void bounce() {
        // Bounce off the left or right wall
        if (this.xPosition - this.radius <= 0 || this.xPosition + this.radius >= 800) {
            this.xVelocity = -this.xVelocity;
        }
        
        // Bounce off the top wall
        if (this.yPosition - this.radius <= 0) {
            this.yVelocity = -this.yVelocity;
        }
        
        // Note: No bounce handling for bottom wall (ball is lost if it goes below screen)
    }

    /**
     * Gets the current x-coordinate of the ball.
     *
     * @return the x-coordinate of the ball
     */
    public double getXPosition() {
        return this.xPosition;
    }

    /**
     * Gets the current y-coordinate of the ball.
     *
     * @return the y-coordinate of the ball
     */
    public double getYPosition() {
        return this.yPosition;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public double getRadius() {
        return this.radius;
    }

    /**
     * Gets the x-component of the ball's velocity.
     *
     * @return the x-velocity of the ball
     */
    public double getXVelocity() {
        return this.xVelocity;
    }

    /**
     * Gets the y-component of the ball's velocity.
     *
     * @return the y-velocity of the ball
     */
    public double getYVelocity() {
        return this.yVelocity;
    }
}