/**
 * Ball class represents the ball that bounces around the screen.
 * This class handles the movement and bouncing of the ball.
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
    
    /** The speed of the ball. */
    private double speed;

    /**
     * Default constructor to initialize the ball with default values.
     */
    public Ball() {
        this.x = 400.0;  // Center of screen
        this.y = 300.0;  // Center of screen
        this.radius = 10.0;
        this.dx = 2.0;   // Horizontal velocity
        this.dy = -2.0;  // Vertical velocity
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
     * Handles bouncing off walls and objects.
     * In a full implementation, this would check for collisions with walls,
     * paddle, and bricks.
     */
    public void bounce() {
        // Simple bouncing logic - reverse direction when hitting walls
        // Left and right walls
        if (this.x - this.radius <= 0 || this.x + this.radius >= 800) {
            this.dx = -this.dx;
        }
        
        // Top wall
        if (this.y - this.radius <= 0) {
            this.dy = -this.dy;
        }
        
        // Bottom wall (game over condition)
        if (this.y + this.radius >= 600) {
            // Reset ball position for demo purposes
            this.x = 400.0;
            this.y = 300.0;
            this.dx = 2.0;
            this.dy = -2.0;
        }
    }
}