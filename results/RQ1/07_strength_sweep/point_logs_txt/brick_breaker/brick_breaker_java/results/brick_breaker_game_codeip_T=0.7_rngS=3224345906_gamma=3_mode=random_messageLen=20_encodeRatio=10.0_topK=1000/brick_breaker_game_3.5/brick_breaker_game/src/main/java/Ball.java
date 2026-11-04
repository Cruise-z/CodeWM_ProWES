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
    
    /** The horizontal speed of the ball */
    private int speedX;
    
    /** The vertical speed of the ball */
    private int speedY;

    /**
     * Constructor to initialize the ball with default values.
     */
    public Ball() {
        this.x = 400; // Default x position (center of screen)
        this.y = 300; // Default y position (center of screen)
        this.radius = 10; // Default radius
        this.speedX = 3; // Default horizontal speed
        this.speedY = -3; // Default vertical speed (upwards)
    }

    /**
     * Moves the ball based on its current position and speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Handles bouncing of the ball off walls and bricks.
     */
    public void bounce() {
        // Bounce off left wall
        if (this.x - this.radius <= 0) {
            this.speedX = Math.abs(this.speedX);
        }
        
        // Bounce off right wall
        if (this.x + this.radius >= 800) { // Assuming screen width is 800
            this.speedX = -Math.abs(this.speedX);
        }
        
        // Bounce off top wall
        if (this.y - this.radius <= 0) {
            this.speedY = Math.abs(this.speedY);
        }
        
        // Ball falls below the paddle (game over condition)
        if (this.y + this.radius >= 600) { // Assuming screen height is 600
            // Reset ball position for demonstration
            this.x = 400;
            this.y = 300;
            this.speedX = 3;
            this.speedY = -3;
        }
    }
}