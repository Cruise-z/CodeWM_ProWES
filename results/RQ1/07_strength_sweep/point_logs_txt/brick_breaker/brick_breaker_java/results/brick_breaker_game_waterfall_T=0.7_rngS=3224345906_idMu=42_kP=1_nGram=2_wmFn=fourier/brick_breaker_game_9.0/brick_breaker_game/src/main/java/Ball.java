/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing of the ball.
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
    private static final double RADIUS = 10.0;
    
    /** The default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;
    
    /** Default constructor initializes the ball at the center of the screen with random direction. */
    public Ball() {
        this.xPosition = 0.0;
        this.yPosition = 0.0;
        this.xVelocity = DEFAULT_SPEED;
        this.yVelocity = DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.xPosition += this.xVelocity;
        this.yPosition += this.yVelocity;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     */
    public void bounce() {
        // Reverse x-velocity when hitting left or right walls
        if (this.xPosition <= RADIUS || this.xPosition >= 1000 - RADIUS) {
            this.xVelocity = -this.xVelocity;
        }
        
        // Reverse y-velocity when hitting top wall
        if (this.yPosition <= RADIUS) {
            this.yVelocity = -this.yVelocity;
        }
        
        // Note: Bottom wall collision is handled by game logic
    }
    
    /**
     * Gets the current x-position of the ball.
     *
     * @return the x-position of the ball
     */
    public double getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the current y-position of the ball.
     *
     * @return the y-position of the ball
     */
    public double getYPosition() {
        return this.yPosition;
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
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public double getRadius() {
        return RADIUS;
    }
}