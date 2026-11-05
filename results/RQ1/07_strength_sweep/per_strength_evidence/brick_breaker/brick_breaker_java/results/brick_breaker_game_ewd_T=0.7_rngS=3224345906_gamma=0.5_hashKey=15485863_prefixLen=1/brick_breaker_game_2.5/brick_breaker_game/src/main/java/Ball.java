/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing behavior of the ball.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The horizontal velocity of the ball. */
    private double velocityX;
    
    /** The vertical velocity of the ball. */
    private double velocityY;
    
    /** The speed at which the ball moves. */
    private double speed;

    /**
     * Constructs a new Ball with default properties.
     */
    public Ball() {
        this.x = 400.0;
        this.y = 300.0;
        this.radius = 10.0;
        this.velocityX = 2.0;
        this.velocityY = -2.0;
        this.speed = 5.0;
    }

    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Checks for bouncing off walls and reverses velocity accordingly.
     * Simulates bouncing off the left, right, and top walls.
     * Bottom wall collision is handled by the game logic.
     */
    public void bounce() {
        // Bounce off the left wall
        if (this.x - this.radius <= 0) {
            this.velocityX = Math.abs(this.velocityX);
        }
        
        // Bounce off the right wall
        if (this.x + this.radius >= 800) {
            this.velocityX = -Math.abs(this.velocityX);
        }
        
        // Bounce off the top wall
        if (this.y - this.radius <= 0) {
            this.velocityY = Math.abs(this.velocityY);
        }
    }
}