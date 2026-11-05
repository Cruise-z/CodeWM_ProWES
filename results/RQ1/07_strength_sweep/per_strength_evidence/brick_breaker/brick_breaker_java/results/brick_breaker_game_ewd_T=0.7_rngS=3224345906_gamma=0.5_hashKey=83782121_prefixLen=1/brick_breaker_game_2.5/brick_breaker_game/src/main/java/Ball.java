/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing mechanics.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private int x;
    
    /** The y-coordinate of the ball's position. */
    private int y;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The horizontal velocity of the ball. */
    private int dx;
    
    /** The vertical velocity of the ball. */
    private int dy;
    
    /** The default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;
    
    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = 200;      // Default x position (center of game area)
        this.y = 200;      // Default y position (center of game area)
        this.radius = 10;  // Default radius
        this.dx = DEFAULT_SPEED;  // Default horizontal speed
        this.dy = DEFAULT_SPEED;  // Default vertical speed
    }
    
    /**
     * Moves the ball based on its current position and velocity.
     * This method updates the ball's x and y coordinates to simulate movement.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     * This method reverses the vertical velocity when bouncing off the top/bottom walls,
     * and the horizontal velocity when bouncing off the left/right walls.
     */
    public void bounce() {
        // Reverse vertical direction when hitting top or bottom wall
        if (this.y <= 0 || this.y >= 400 - 2 * radius) {
            this.dy = -this.dy;
        }
        
        // Reverse horizontal direction when hitting left or right wall
        if (this.x <= 0 || this.x >= 400 - 2 * radius) {
            this.dx = -this.dx;
        }
    }
    
    /**
     * Gets the current x-coordinate of the ball.
     *
     * @return the x-coordinate of the ball
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the ball.
     *
     * @return the y-coordinate of the ball
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return this.radius;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity of the ball
     */
    public int getDx() {
        return this.dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity of the ball
     */
    public int getDy() {
        return this.dy;
    }
}