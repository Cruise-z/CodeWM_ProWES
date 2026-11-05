/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement and bouncing physics.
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
     * Moves the ball based on its current position and velocity.
     * Updates the ball's position by adding the velocity components.
     */
    public void move() {
        this.x += dx;
        this.y += dy;
    }
    
    /**
     * Handles the bouncing of the ball when it hits surfaces.
     * Reverses the appropriate velocity component(s) to simulate bouncing.
     */
    public void bounce() {
        // Simple bouncing logic - reverse direction when hitting boundaries
        // In a real implementation, this would check for collisions with other objects
        if (this.x <= radius || this.x >= 1000 - radius) {  // Assuming screen width is 1000
            this.dx = -this.dx;
        }
        if (this.y <= radius) {  // Assuming top of screen is 0
            this.dy = -this.dy;
        }
        // Note: No bottom boundary check here for simplicity
    }
}