/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the movement and bouncing behavior of the ball.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private int x;
    
    /** The y-coordinate of the ball's position. */
    private int y;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The horizontal speed of the ball. */
    private int speedX;
    
    /** The vertical speed of the ball. */
    private int speedY;
    
    /** Default constructor for the Ball class. */
    public Ball() {
        this.x = 195;   // Default x position (center of the screen)
        this.y = 350;   // Default y position (above the paddle)
        this.radius = 10;   // Default radius
        this.speedX = 3;   // Default horizontal speed
        this.speedY = -3;   // Default vertical speed (moving upward)
    }
    
    /**
     * Moves the ball based on its current speed.
     * Updates the ball's position according to its velocity.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }
    
    /**
     * Handles bouncing behavior when the ball hits surfaces.
     * Reverses the vertical velocity to simulate a bounce.
     */
    public void bounce() {
        speedY = -speedY;
    }
    
    /**
     * Gets the current x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
}