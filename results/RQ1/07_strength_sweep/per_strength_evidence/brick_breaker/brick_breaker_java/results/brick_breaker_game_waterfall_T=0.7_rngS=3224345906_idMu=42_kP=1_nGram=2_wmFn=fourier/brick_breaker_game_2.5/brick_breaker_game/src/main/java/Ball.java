/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement and bouncing logic.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The velocity of the ball in the x-direction. */
    private double velocityX;
    
    /** The velocity of the ball in the y-direction. */
    private double velocityY;
    
    /** The radius of the ball. */
    private static final double RADIUS = 10.0;
    
    /** The default speed of the ball. */
    private static final double SPEED = 3.0;
    
    /** Default constructor for Ball class. */
    public Ball() {
        // Initialize ball at the center of the screen
        this.x = 0.0;
        this.y = 0.0;
        // Set initial velocity
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off walls.
     * This method changes the ball's velocity when it hits a wall.
     */
    public void bounce() {
        // Bounce off the left wall
        if (this.x - RADIUS <= 0) {
            this.velocityX = Math.abs(this.velocityX);
        }
        
        // Bounce off the right wall
        if (this.x + RADIUS >= 800) { // Assuming screen width is 800
            this.velocityX = -Math.abs(this.velocityX);
        }
        
        // Bounce off the top wall
        if (this.y - RADIUS <= 0) {
            this.velocityY = Math.abs(this.velocityY);
        }
        
        // Ball falls below the paddle (game over condition)
        if (this.y + RADIUS > 600) { // Assuming screen height is 600
            // Reset ball position
            this.x = 400; // Center of screen
            this.y = 300; // Center of screen
            // Reset velocity
            this.velocityX = SPEED;
            this.velocityY = -SPEED;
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
        return this.RADIUS;
    }
}