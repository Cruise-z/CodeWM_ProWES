/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** The x-coordinate of the ball */
    private double x;
    
    /** The y-coordinate of the ball */
    private double y;
    
    /** The radius of the ball */
    private double radius;
    
    /** The horizontal velocity of the ball */
    private double velocityX;
    
    /** The vertical velocity of the ball */
    private double velocityY;
    
    /** The speed of the ball */
    private double speed;

    /**
     * Default constructor for Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = 400.0;  // Default x position (center of screen)
        this.y = 300.0;  // Default y position (center of screen)
        this.radius = 10.0;  // Default radius
        this.velocityX = 2.0;  // Default horizontal velocity
        this.velocityY = -2.0;  // Default vertical velocity (upwards)
        this.speed = 2.0;  // Default speed
    }

    /**
     * Moves the ball according to its velocity.
     * This method should be called to update the ball's position.
     */
    public void move() {
        // Update ball position based on velocity
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Handles bouncing behavior when the ball hits walls or objects.
     * Reverses velocity components as appropriate.
     */
    public void bounce() {
        // Bounce off left wall
        if (this.x - this.radius <= 0) {
            this.velocityX = Math.abs(this.velocityX);
            this.x = this.radius; // Prevent sticking to wall
        }
        
        // Bounce off right wall
        if (this.x + this.radius >= 800) {  // Assuming screen width is 800
            this.velocityX = -Math.abs(this.velocityX);
            this.x = 800 - this.radius; // Prevent sticking to wall
        }
        
        // Bounce off top wall
        if (this.y - this.radius <= 0) {
            this.velocityY = Math.abs(this.velocityY);
            this.y = this.radius; // Prevent sticking to wall
        }
        
        // Ball falls below screen (game over condition)
        if (this.y + this.radius >= 600) {  // Assuming screen height is 600
            // Reset ball position for demo purposes
            this.x = 400.0;
            this.y = 300.0;
            this.velocityX = 2.0;
            this.velocityY = -2.0;
        }
    }

    /**
     * Gets the x-coordinate of the ball.
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the ball.
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the radius of the ball.
     * @return the radius
     */
    public double getRadius() {
        return this.radius;
    }

    /**
     * Gets the horizontal velocity of the ball.
     * @return the horizontal velocity
     */
    public double getVelocityX() {
        return this.velocityX;
    }

    /**
     * Gets the vertical velocity of the ball.
     * @return the vertical velocity
     */
    public double getVelocityY() {
        return this.velocityY;
    }
}