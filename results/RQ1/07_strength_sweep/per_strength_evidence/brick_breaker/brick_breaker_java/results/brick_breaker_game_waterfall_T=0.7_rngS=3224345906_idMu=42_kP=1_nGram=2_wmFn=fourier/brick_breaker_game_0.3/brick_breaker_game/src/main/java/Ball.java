/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing of the ball.
 */
public class Ball {
    
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The speed of the ball in the x direction. */
    private double speedX;
    
    /** The speed of the ball in the y direction. */
    private double speedY;
    
    /** The default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;
    
    /** The default radius of the ball. */
    private static final double DEFAULT_RADIUS = 10.0;
    
    /**
     * Default constructor that initializes the ball with default values.
     */
    public Ball() {
        this.x = 400.0;  // Default x position
        this.y = 300.0;  // Default y position
        this.radius = DEFAULT_RADIUS;
        this.speedX = DEFAULT_SPEED;
        this.speedY = DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball by updating its position based on its speed.
     * This method updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its speed.
     * This method reverses the y-speed to simulate bouncing off the top or bottom,
     * and reverses the x-speed to simulate bouncing off the sides.
     */
    public void bounce() {
        // Bounce off the left or right wall
        if (this.x - this.radius <= 0 || this.x + this.radius >= 800) {
            this.speedX = -this.speedX;
        }
        
        // Bounce off the top wall
        if (this.y - this.radius <= 0) {
            this.speedY = -this.speedY;
        }
        
        // Note: No bounce on bottom wall as that's where the game ends
    }
    
    /**
     * Gets the current x-coordinate of the ball.
     *
     * @return the x-coordinate of the ball
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the ball.
     *
     * @return the y-coordinate of the ball
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public double getRadius() {
        return this.radius;
    }
    
    /**
     * Gets the speed of the ball in the x direction.
     *
     * @return the speed of the ball in the x direction
     */
    public double getSpeedX() {
        return this.speedX;
    }
    
    /**
     * Gets the speed of the ball in the y direction.
     *
     * @return the speed of the ball in the y direction
     */
    public double getSpeedY() {
        return this.speedY;
    }
}