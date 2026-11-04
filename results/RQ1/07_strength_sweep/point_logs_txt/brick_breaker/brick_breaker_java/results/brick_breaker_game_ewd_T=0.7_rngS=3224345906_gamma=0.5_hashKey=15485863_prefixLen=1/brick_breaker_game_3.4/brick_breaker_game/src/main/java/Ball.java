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
        this.xPosition = 0.0;
        this.yPosition = 0.0;
        this.xVelocity = 2.0;
        this.yVelocity = 2.0;
        this.radius = 10.0;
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
     * Reverses the appropriate velocity component(s) based on collision.
     */
    public void bounce() {
        // Bounce off the left or right wall
        if (this.xPosition <= 0 || this.xPosition >= 800) {
            this.xVelocity = -this.xVelocity;
        }
        
        // Bounce off the top wall
        if (this.yPosition <= 0) {
            this.yVelocity = -this.yVelocity;
        }
        
        // Ball goes below the paddle (game over condition)
        if (this.yPosition > 600) {
            // Reset ball position for simplicity
            this.xPosition = 400;
            this.yPosition = 300;
            this.xVelocity = 2.0;
            this.yVelocity = 2.0;
        }
    }

    // Getters and setters for the ball properties
    public double getxPosition() {
        return xPosition;
    }

    public void setxPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    public double getyPosition() {
        return yPosition;
    }

    public void setyPosition(double yPosition) {
        this.yPosition = yPosition;
    }

    public double getxVelocity() {
        return xVelocity;
    }

    public void setxVelocity(double xVelocity) {
        this.xVelocity = xVelocity;
    }

    public double getyVelocity() {
        return yVelocity;
    }

    public void setyVelocity(double yVelocity) {
        this.yVelocity = yVelocity;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}