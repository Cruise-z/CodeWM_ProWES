/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing behavior of the ball.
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
    
    /** The minimum x-coordinate boundary for the ball. */
    private static final double MIN_X = RADIUS;
    
    /** The maximum x-coordinate boundary for the ball. */
    private static final double MAX_X = 790.0; // Assuming game window width is 800
    
    /** The minimum y-coordinate boundary for the ball. */
    private static final double MIN_Y = RADIUS;
    
    /** The maximum y-coordinate boundary for the ball. */
    private static final double MAX_Y = 590.0; // Assuming game window height is 600
    
    /**
     * Default constructor initializes the ball at the center of the screen
     * with an initial velocity.
     */
    public Ball() {
        this.x = 400.0; // Centered horizontally
        this.y = 300.0; // Centered vertically
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }
    
    /**
     * Moves the ball according to its current velocity.
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Handles bouncing behavior when the ball hits walls or objects.
     * Reverses the appropriate velocity component when a boundary is hit.
     */
    public void bounce() {
        // Bounce off the left wall
        if (this.x <= MIN_X) {
            this.velocityX = Math.abs(this.velocityX);
            this.x = MIN_X;
        }
        
        // Bounce off the right wall
        if (this.x >= MAX_X) {
            this.velocityX = -Math.abs(this.velocityX);
            this.x = MAX_X;
        }
        
        // Bounce off the top wall
        if (this.y <= MIN_Y) {
            this.velocityY = Math.abs(this.velocityY);
            this.y = MIN_Y;
        }
        
        // Bounce off the bottom wall (game over condition)
        if (this.y >= MAX_Y) {
            this.velocityY = -Math.abs(this.velocityY);
            this.y = MAX_Y;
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
    
    /**
     * Gets the velocity in the x-direction.
     *
     * @return the velocityX
     */
    public double getVelocityX() {
        return this.velocityX;
    }
    
    /**
     * Gets the velocity in the y-direction.
     *
     * @return the velocityY
     */
    public double getVelocityY() {
        return this.velocityY;
    }
}