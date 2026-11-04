/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and bouncing logic.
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
     * Default constructor for Ball.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = 400;      // Default x position (center of screen)
        this.y = 300;      // Default y position (center of screen)
        this.radius = 10;  // Default radius
        this.speedX = 3;   // Default horizontal speed
        this.speedY = -3;  // Default vertical speed (moving up)
    }

    /**
     * Moves the ball by updating its position based on speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Handles bouncing logic when the ball hits walls or objects.
     * Reverses the appropriate speed direction.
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
        
        // Note: No bounce logic for bottom wall as it's where the game ends
    }

    // Getters for testing and potential future use
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getRadius() {
        return this.radius;
    }

    public int getSpeedX() {
        return this.speedX;
    }

    public int getSpeedY() {
        return this.speedY;
    }
}