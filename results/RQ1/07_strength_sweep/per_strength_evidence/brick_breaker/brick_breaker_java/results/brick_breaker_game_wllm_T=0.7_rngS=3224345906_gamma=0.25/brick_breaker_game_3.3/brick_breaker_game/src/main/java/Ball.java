/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing behavior of the ball.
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
     * Constructs a new Ball with default properties.
     */
    public Ball() {
        this.x = 400.0;
        this.y = 300.0;
        this.radius = 10.0;
        this.dx = 2.0;
        this.dy = -2.0;
        this.speed = 2.0;
    }

    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position according to its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Handles bouncing behavior when the ball hits walls.
     * Reverses the appropriate velocity component when hitting boundaries.
     */
    public void bounce() {
        // Bounce off left wall
        if (this.x - this.radius <= 0) {
            this.dx = Math.abs(this.dx);
        }
        
        // Bounce off right wall
        if (this.x + this.radius >= 800) {
            this.dx = -Math.abs(this.dx);
        }
        
        // Bounce off top wall
        if (this.y - this.radius <= 0) {
            this.dy = Math.abs(this.dy);
        }
        
        // Ball falls below the screen (game over condition)
        if (this.y + this.radius >= 600) {
            this.dy = -Math.abs(this.dy);
        }
    }
}