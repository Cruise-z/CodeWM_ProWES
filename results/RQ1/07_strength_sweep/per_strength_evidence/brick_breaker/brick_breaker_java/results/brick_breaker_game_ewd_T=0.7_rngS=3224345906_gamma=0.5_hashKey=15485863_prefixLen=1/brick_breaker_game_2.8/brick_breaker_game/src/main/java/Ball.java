/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing behavior of the ball.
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
    
    /** The speed at which the ball moves. */
    private double speed;

    /**
     * Constructs a new Ball with default properties.
     */
    public Ball() {
        this.x = 400.0;  // Start in the middle of the screen
        this.y = 300.0;  // Start in the middle of the screen
        this.radius = 10.0;
        this.velocityX = 2.0;
        this.velocityY = -2.0;
        this.speed = 5.0;
    }

    /**
     * Moves the ball according to its velocity.
     * Updates the ball's position based on current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Handles bouncing behavior when the ball hits walls or objects.
     * Reverses velocity when collision occurs with vertical or horizontal boundaries.
     */
    public void bounce() {
        // Bounce off left and right walls
        if (this.x - this.radius <= 0 || this.x + this.radius >= 800) {
            this.velocityX = -this.velocityX;
        }
        
        // Bounce off top wall
        if (this.y - this.radius <= 0) {
            this.velocityY = -this.velocityY;
        }
        
        // Ball goes below the screen (game over condition)
        if (this.y + this.radius >= 600) {
            // Reset ball position for demonstration purposes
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
}