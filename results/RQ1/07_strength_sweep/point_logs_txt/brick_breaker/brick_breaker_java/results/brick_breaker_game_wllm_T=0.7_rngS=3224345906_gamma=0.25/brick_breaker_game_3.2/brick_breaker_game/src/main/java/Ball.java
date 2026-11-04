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
    
    /** The width of the game area. */
    private static final double GAME_WIDTH = 800.0;
    
    /** The height of the game area. */
    private static final double GAME_HEIGHT = 600.0;

    /**
     * Constructs a new Ball with default properties.
     */
    public Ball() {
        this.x = 400.0;
        this.y = 300.0;
        this.radius = 10.0;
        this.speedX = 3.0;
        this.speedY = -3.0;
    }

    /**
     * Moves the ball based on its current speed.
     * Updates the ball's position according to its velocity.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Checks for collisions with walls and bounces the ball accordingly.
     * The ball reverses direction when it hits a wall.
     */
    public void bounce() {
        // Bounce off left wall
        if (this.x - this.radius <= 0) {
            this.speedX = Math.abs(this.speedX);
            this.x = this.radius; // Prevent the ball from getting stuck
        }
        
        // Bounce off right wall
        if (this.x + this.radius >= GAME_WIDTH) {
            this.speedX = -Math.abs(this.speedX);
            this.x = GAME_WIDTH - this.radius; // Prevent the ball from getting stuck
        }
        
        // Bounce off top wall
        if (this.y - this.radius <= 0) {
            this.speedY = Math.abs(this.speedY);
            this.y = this.radius; // Prevent the ball from getting stuck
        }
        
        // Ball goes below the bottom - game over condition (optional)
        // For simplicity, we won't handle this case here
    }
}