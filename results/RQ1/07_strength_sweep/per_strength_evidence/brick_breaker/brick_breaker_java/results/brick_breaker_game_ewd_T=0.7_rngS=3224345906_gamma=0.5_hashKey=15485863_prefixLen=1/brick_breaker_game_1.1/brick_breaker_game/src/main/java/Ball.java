/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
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
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = 400.0;  // Default x position (center of screen)
        this.y = 300.0;  // Default y position (center of screen)
        this.radius = 10.0;  // Default radius
        this.velocityX = 2.0;  // Default horizontal velocity
        this.velocityY = -2.0;  // Default vertical velocity (upward)
        this.speed = 2.0;  // Default speed
    }

    /**
     * Moves the ball by updating its position based on velocity.
     * This method updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Handles bouncing behavior when the ball hits walls or objects.
     * This method reverses the appropriate velocity component(s) to simulate bouncing.
     */
    public void bounce() {
        // Simple wall bouncing - reverse direction when hitting boundaries
        if (this.x - this.radius <= 0 || this.x + this.radius >= 800) {  // Assuming screen width is 800
            this.velocityX = -this.velocityX;
        }
        
        if (this.y - this.radius <= 0) {  // Top wall
            this.velocityY = -this.velocityY;
        }
        
        // Bottom wall - game over condition (optional)
        // if (this.y + this.radius >= 600) {  // Assuming screen height is 600
        //     // Handle game over logic here
        // }
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public double getRadius() {
        return this.radius;
    }

    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public double getVelocityX() {
        return this.velocityX;
    }

    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public double getVelocityY() {
        return this.velocityY;
    }
}