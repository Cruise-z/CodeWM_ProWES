/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement and bouncing logic.
 */
public class Ball {
    
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The x-component of the ball's velocity. */
    private double velocityX;
    
    /** The y-component of the ball's velocity. */
    private double velocityY;
    
    /** Default constructor for the Ball class. */
    public Ball() {
        this.x = 0.0;
        this.y = 0.0;
        this.radius = 10.0;
        this.velocityX = 2.0;
        this.velocityY = 2.0;
    }
    
    /**
     * Moves the ball based on its current position and velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Bounces the ball off surfaces by reversing its velocity.
     */
    public void bounce() {
        // Reverse velocity when hitting walls (simplified)
        if (x <= radius || x >= 1000 - radius) {  // Assuming screen width is 1000
            velocityX = -velocityX;
        }
        if (y <= radius) {  // Assuming screen height is 600, and top wall is at y=0
            velocityY = -velocityY;
        }
    }
}