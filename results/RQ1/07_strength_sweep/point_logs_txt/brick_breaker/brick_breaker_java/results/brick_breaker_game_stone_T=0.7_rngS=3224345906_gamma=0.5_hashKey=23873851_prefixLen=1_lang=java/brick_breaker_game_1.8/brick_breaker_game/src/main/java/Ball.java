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
     * Handles bouncing off surfaces.
     * In a full implementation, this would check for collisions with walls,
     * paddle, and bricks.
     */
    public void bounce() {
        // Simple bounce logic - reverse direction when hitting boundaries
        // This is a simplified implementation for demonstration purposes
        if (this.x <= this.radius || this.x >= 1000 - this.radius) {
            this.dx = -this.dx;
        }
        if (this.y <= this.radius || this.y >= 600 - this.radius) {
            this.dy = -this.dy;
        }
    }
}