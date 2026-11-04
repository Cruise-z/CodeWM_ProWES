/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement logic and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball */
    private int x;
    
    /** The y-coordinate of the ball */
    private int y;
    
    /** The radius of the ball */
    private int radius;
    
    /** The speed in the x direction */
    private int speedX;
    
    /** The speed in the y direction */
    private int speedY;

    /**
     * Constructor to initialize the ball with default values.
     */
    public Ball() {
        this.x = 400; // Default x position
        this.y = 300; // Default y position
        this.radius = 10; // Default radius
        this.speedX = 3; // Default speed in x direction
        this.speedY = -3; // Default speed in y direction
    }

    /**
     * Moves the ball based on its current speed.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }

    /**
     * Handles bouncing behavior when the ball hits boundaries or objects.
     * In a real implementation, this would check for collisions with walls, paddle, and bricks.
     */
    public void bounce() {
        // Simple bouncing logic - would be enhanced in a full implementation
        // For now, we just change direction if ball hits top or bottom boundary
        if (y <= 0 || y >= 600) { // Assuming screen height is 600
            speedY = -speedY;
        }
        
        // Would add left/right boundary checks in a full implementation
    }
}