/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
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
     * Default constructor for the Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = 400.0;  // Default x position
        this.y = 300.0;  // Default y position
        this.radius = 10.0;  // Default radius
        this.dx = 2.0;  // Default horizontal velocity
        this.dy = -2.0;  // Default vertical velocity
        this.speed = 2.0;  // Default speed
    }

    /**
     * Moves the ball based on its current velocity.
     * This method updates the ball's x and y coordinates to simulate movement.
     */
    public void move() {
        // Update the ball's position based on velocity
        this.x += this.dx;
        this.y += this.dy;
        
        // Print a message to indicate the method was called
        System.out.println("Ball moved to (" + this.x + ", " + this.y + ")");
    }

    /**
     * Handles bouncing behavior when the ball hits walls or objects.
     * This method reverses the appropriate velocity component(s) to simulate bouncing.
     */
    public void bounce() {
        // In a real implementation, this would check for collisions
        // and reverse velocity accordingly
        // For now, we'll just print a message to indicate the method was called
        System.out.println("Ball bounced");
    }
}