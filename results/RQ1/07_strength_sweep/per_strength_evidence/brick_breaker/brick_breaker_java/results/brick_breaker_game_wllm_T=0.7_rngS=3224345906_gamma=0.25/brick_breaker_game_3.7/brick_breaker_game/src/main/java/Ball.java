/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing behavior of the ball.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The horizontal velocity of the ball. */
    private double velocityX;
    
    /** The vertical velocity of the ball. */
    private double velocityY;
    
    /** The speed of the ball. */
    private double speed;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default properties.
     */
    public Ball() {
        this.x = 400.0;  // Default x position (center of screen)
        this.y = 300.0;  // Default y position (center of screen)
        this.radius = 10.0;  // Default radius
        this.velocityX = 2.0;  // Default horizontal velocity
        this.velocityY = -2.0;  // Default vertical velocity
        this.speed = 2.0;  // Default speed
    }

    /**
     * Moves the ball based on its current position and velocity.
     * This method updates the ball's x and y coordinates to simulate movement.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }

    /**
     * Handles bouncing behavior when the ball hits walls or objects.
     * This method reverses the appropriate velocity component when bouncing occurs.
     */
    public void bounce() {
        // Bounce off left wall
        if (x - radius <= 0) {
            velocityX = Math.abs(velocityX);
            x = radius; // Prevents ball from getting stuck
        }
        
        // Bounce off right wall
        if (x + radius >= 800) {  // Assuming screen width is 800
            velocityX = -Math.abs(velocityX);
            x = 800 - radius; // Prevents ball from getting stuck
        }
        
        // Bounce off top wall
        if (y - radius <= 0) {
            velocityY = Math.abs(velocityY);
            y = radius; // Prevents ball from getting stuck
        }
        
        // Note: No bounce logic for bottom wall here as that's considered a game over condition
    }

    /**
     * Resets the ball to its initial position and velocity.
     * This method is called when initializing or restarting the game.
     */
    public void resetPosition() {
        this.x = 400.0;
        this.y = 300.0;
    }

    /**
     * Resets the ball's velocity to default values.
     * This method is called when initializing or restarting the game.
     */
    public void resetVelocity() {
        this.velocityX = 2.0;
        this.velocityY = -2.0;
    }

    // Getters for ball properties
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getRadius() {
        return radius;
    }

    public double getVelocityX() {
        return velocityX;
    }

    public double getVelocityY() {
        return velocityY;
    }
}