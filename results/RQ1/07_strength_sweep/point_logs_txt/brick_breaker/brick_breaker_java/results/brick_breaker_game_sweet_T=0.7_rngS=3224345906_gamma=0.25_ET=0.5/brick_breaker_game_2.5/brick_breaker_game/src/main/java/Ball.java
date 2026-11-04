/**
 * Ball class represents the ball in the Brick Breaker game.
 * The ball moves around the game area and bounces off walls and bricks.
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

    /**
     * Constructs a new Ball with default properties.
     */
    public Ball() {
        this.x = 400.0;  // Default x position (center of screen)
        this.y = 300.0;  // Default y position (center of screen)
        this.radius = 10.0;  // Default radius
        this.speedX = DEFAULT_SPEED;  // Default horizontal speed
        this.speedY = DEFAULT_SPEED;  // Default vertical speed
    }

    /**
     * Moves the ball based on its current speed and position.
     * Updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Checks for collisions with walls and changes the ball's direction accordingly.
     * Bounces the ball off the left, right, and top walls.
     * The bottom wall is intentionally not handled to allow the game to end when ball falls.
     */
    public void bounce() {
        // Bounce off the left wall
        if (this.x - this.radius <= 0) {
            this.speedX = Math.abs(this.speedX);
            this.x = this.radius; // Prevents ball from getting stuck
        }
        
        // Bounce off the right wall
        if (this.x + this.radius >= 800) {  // Assuming screen width is 800
            this.speedX = -Math.abs(this.speedX);
            this.x = 800 - this.radius; // Prevents ball from getting stuck
        }
        
        // Bounce off the top wall
        if (this.y - this.radius <= 0) {
            this.speedY = Math.abs(this.speedY);
            this.y = this.radius; // Prevents ball from getting stuck
        }
    }
}