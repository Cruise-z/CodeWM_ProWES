/**
 * Ball class represents the ball object in the Brick Breaker game.
 * The ball bounces around the screen and interacts with the paddle and bricks.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The speed of the ball in the x-direction. */
    private double speedX;
    
    /** The speed of the ball in the y-direction. */
    private double speedY;
    
    /** The default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = 400.0;  // Default x position
        this.y = 300.0;  // Default y position
        this.radius = 10.0;  // Default radius
        this.speedX = DEFAULT_SPEED;  // Default speed in x-direction
        this.speedY = DEFAULT_SPEED;  // Default speed in y-direction
    }

    /**
     * Moves the ball.
     * Updates the ball's position based on its current speed.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }

    /**
     * Handles bouncing of the ball.
     * Changes the ball's direction when it hits the walls or other objects.
     */
    public void bounce() {
        // Bounce off the left or right wall
        if (x - radius <= 0 || x + radius >= 800) {
            speedX = -speedX;
        }
        
        // Bounce off the top wall
        if (y - radius <= 0) {
            speedY = -speedY;
        }
        
        // Ball goes below the paddle (game over condition)
        if (y + radius >= 600) {
            // Reset ball position
            x = 400.0;
            y = 300.0;
            speedX = DEFAULT_SPEED;
            speedY = DEFAULT_SPEED;
        }
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Gets the speed of the ball in the x-direction.
     *
     * @return the speed in x-direction
     */
    public double getSpeedX() {
        return speedX;
    }

    /**
     * Gets the speed of the ball in the y-direction.
     *
     * @return the speed in y-direction
     */
    public double getSpeedY() {
        return speedY;
    }
}