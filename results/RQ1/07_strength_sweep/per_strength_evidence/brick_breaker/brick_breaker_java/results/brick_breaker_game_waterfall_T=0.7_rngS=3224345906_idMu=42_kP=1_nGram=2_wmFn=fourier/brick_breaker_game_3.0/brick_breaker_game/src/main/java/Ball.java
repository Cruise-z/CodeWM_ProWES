/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement and bouncing logic.
 */
public class Ball {
    
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The horizontal velocity of the ball. */
    private double dx;
    
    /** The vertical velocity of the ball. */
    private double dy;
    
    /** The speed at which the ball moves. */
    private double speed;
    
    /** Default constructor for the Ball class. */
    public Ball() {
        this.x = 0.0;
        this.y = 0.0;
        this.radius = 10.0;
        this.dx = 2.0;
        this.dy = 2.0;
        this.speed = 2.0;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     */
    public void bounce() {
        // Reverse horizontal direction if ball hits left or right wall
        if (this.x <= this.radius || this.x >= 1000 - this.radius) {
            this.dx = -this.dx;
        }
        
        // Reverse vertical direction if ball hits top wall
        if (this.y <= this.radius) {
            this.dy = -this.dy;
        }
        
        // Note: No bounce logic for bottom wall since that would end the game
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