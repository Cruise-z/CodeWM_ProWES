/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private int x;
    
    /** The y-coordinate of the ball's position. */
    private int y;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The horizontal velocity of the ball. */
    private int velocityX;
    
    /** The vertical velocity of the ball. */
    private int velocityY;
    
    /** The width of the game area. */
    private int gameWidth;
    
    /** The height of the game area. */
    private int gameHeight;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default properties.
     */
    public Ball() {
        this.x = 400;
        this.y = 300;
        this.radius = 10;
        this.velocityX = 2;
        this.velocityY = -2;
        this.gameWidth = 800;
        this.gameHeight = 600;
    }

    /**
     * Moves the ball according to its velocity.
     * Updates the ball's position based on current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Handles bouncing behavior when the ball hits walls or objects.
     * Reverses velocity when collision occurs with boundaries.
     */
    public void bounce() {
        // Bounce off left wall
        if (this.x - this.radius <= 0) {
            this.velocityX = Math.abs(this.velocityX);
        }
        
        // Bounce off right wall
        if (this.x + this.radius >= this.gameWidth) {
            this.velocityX = -Math.abs(this.velocityX);
        }
        
        // Bounce off top wall
        if (this.y - this.radius <= 0) {
            this.velocityY = Math.abs(this.velocityY);
        }
        
        // Ball falls below the screen (game over condition)
        if (this.y + this.radius >= this.gameHeight) {
            this.velocityY = -Math.abs(this.velocityY);
        }
    }

    /**
     * Sets the position of the ball.
     *
     * @param x the new x-coordinate of the ball
     * @param y the new y-coordinate of the ball
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param velocityX the new horizontal velocity
     * @param velocityY the new vertical velocity
     */
    public void setVelocity(int velocityX, int velocityY) {
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate of the ball
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the ball.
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
}