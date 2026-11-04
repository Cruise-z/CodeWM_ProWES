/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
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
        this.x = 400.0;  // Default x position
        this.y = 300.0;  // Default y position
        this.radius = 10.0;  // Default radius
        this.speedX = DEFAULT_SPEED;  // Default horizontal speed
        this.speedY = DEFAULT_SPEED;  // Default vertical speed
    }

    /**
     * Moves the ball based on its current speed.
     * This method updates the ball's position in the game loop.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Handles bouncing of the ball off walls.
     * Changes the ball's direction when it hits the left, right, or top wall.
     * The bottom wall doesn't cause a bounce in this implementation.
     */
    public void bounce() {
        // Bounce off the left wall
        if (this.x - this.radius <= 0) {
            this.speedX = Math.abs(this.speedX);
        }
        
        // Bounce off the right wall
        if (this.x + this.radius >= 800) {
            this.speedX = -Math.abs(this.speedX);
        }
        
        // Bounce off the top wall
        if (this.y - this.radius <= 0) {
            this.speedY = Math.abs(this.speedY);
        }
        
        // Note: No bounce on bottom wall - ball is lost if it goes below paddle
    }
}