/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, velocity, and movement logic.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The x-component of the ball's velocity. */
    private double velocityX;
    
    /** The y-component of the ball's velocity. */
    private double velocityY;
    
    /** The radius of the ball. */
    private static final int RADIUS = 10;
    
    /** The default speed of the ball. */
    private static final int DEFAULT_SPEED = 2;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball at the default position with default velocity.
     */
    public Ball() {
        this.x = 400.0; // Default x position
        this.y = 300.0; // Default y position
        this.velocityX = DEFAULT_SPEED; // Default x velocity
        this.velocityY = -DEFAULT_SPEED; // Default y velocity
    }

    /**
     * Moves the ball based on its current velocity.
     * This method updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Changes the direction of the ball when it collides with a surface.
     * This method reverses the appropriate velocity component(s).
     */
    public void bounce() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Sets the position of the ball.
     *
     * @param x the new x-coordinate of the ball
     * @param y the new y-coordinate of the ball
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param velocityX the new x-component of the velocity
     * @param velocityY the new y-component of the velocity
     */
    public void setVelocity(double velocityX, double velocityY) {
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate of the ball
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate of the ball
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return RADIUS;
    }

    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     * This is a simplified collision detection method.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + RADIUS > paddle.getX() && 
                   this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   this.y + RADIUS > paddle.getY() && 
                   this.y - RADIUS < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            if (brick.isDestroyed()) {
                return false;
            }
            return (this.x + RADIUS > brick.getX() && 
                   this.x - RADIUS < brick.getX() + brick.getWidth() &&
                   this.y + RADIUS > brick.getY() && 
                   this.y - RADIUS < brick.getY() + brick.getHeight());
        }
        return false;
    }
}