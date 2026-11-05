/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** The current x-coordinate of the ball. */
    private double x;
    
    /** The current y-coordinate of the ball. */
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
        this.x = 400.0;  // Default x position
        this.y = 300.0;  // Default y position
        this.radius = 10.0;  // Default radius
        this.velocityX = 2.0;  // Default horizontal velocity
        this.velocityY = -2.0;  // Default vertical velocity
        this.speed = 2.0;  // Default speed
    }

    /**
     * Moves the ball based on its current velocity.
     * This method updates the ball's position.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Makes the ball bounce off walls.
     * This method reverses the appropriate velocity when the ball hits a wall.
     */
    public void bounce() {
        // Bounce off left wall
        if (this.x - this.radius <= 0) {
            this.velocityX = Math.abs(this.velocityX);
        }
        
        // Bounce off right wall
        if (this.x + this.radius >= 800) {
            this.velocityX = -Math.abs(this.velocityX);
        }
        
        // Bounce off top wall
        if (this.y - this.radius <= 0) {
            this.velocityY = Math.abs(this.velocityY);
        }
        
        // Ball falls below the screen (game over condition)
        if (this.y + this.radius >= 600) {
            this.resetPosition();
            this.resetVelocity();
        }
    }

    /**
     * Resets the ball to its initial position.
     * This method is called at the beginning of each game session.
     */
    public void resetPosition() {
        this.x = 400.0;
        this.y = 300.0;
    }

    /**
     * Resets the ball's velocity to default values.
     * This method is called at the beginning of each game session.
     */
    public void resetVelocity() {
        this.velocityX = 2.0;
        this.velocityY = -2.0;
    }
}