/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 * It handles the movement of the ball and bouncing logic.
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
     * Moves the ball by updating its position based on velocity.
     * This method updates the ball's x and y positions.
     */
    public void move() {
        this.xPosition += this.xVelocity;
        this.yPosition += this.yVelocity;
    }

    /**
     * Handles bouncing logic when the ball hits surfaces.
     * Reverses the appropriate velocity component to simulate bouncing.
     */
    public void bounce() {
        // In a real implementation, this would check for collisions with walls, paddle, and bricks
        // For now, we just reverse the velocity to simulate bouncing
        this.xVelocity = -this.xVelocity;
        this.yVelocity = -this.yVelocity;
    }

    // Getters and setters for ball properties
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