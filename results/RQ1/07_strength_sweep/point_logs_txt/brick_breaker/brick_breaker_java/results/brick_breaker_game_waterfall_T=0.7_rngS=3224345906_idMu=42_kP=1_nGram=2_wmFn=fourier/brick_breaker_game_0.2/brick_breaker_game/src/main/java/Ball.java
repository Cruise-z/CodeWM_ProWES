/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 * The ball moves and bounces off walls, paddle, and bricks.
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
     * Constructor to initialize the ball with default values.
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
     * Moves the ball according to its velocity.
     * Updates the ball's x and y coordinates based on velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Handles bouncing of the ball off walls and objects.
     * Changes the ball's velocity when it hits boundaries or other objects.
     */
    public void bounce() {
        // Bounce off left wall
        if (this.x - this.radius <= 0) {
            this.velocityX = Math.abs(this.velocityX);
            this.x = this.radius; // Prevent sticking to wall
        }
        
        // Bounce off right wall
        if (this.x + this.radius >= 800) { // Assuming screen width is 800 pixels
            this.velocityX = -Math.abs(this.velocityX);
            this.x = 800 - this.radius; // Prevent sticking to wall
        }
        
        // Bounce off top wall
        if (this.y - this.radius <= 0) {
            this.velocityY = Math.abs(this.velocityY);
            this.y = this.radius; // Prevent sticking to wall
        }
        
        // Ball falls below the screen (game over condition)
        if (this.y + this.radius >= 600) { // Assuming screen height is 600 pixels
            // Reset ball position
            this.x = 400.0;
            this.y = 300.0;
            this.velocityX = 2.0;
            this.velocityY = -2.0;
        }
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