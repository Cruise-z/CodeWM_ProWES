/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, velocity, and movement.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Velocity in x direction */
    private int velocityX;
    
    /** Velocity in y direction */
    private int velocityY;
    
    /** Width of the ball */
    private static final int WIDTH = 10;
    
    /** Height of the ball */
    private static final int HEIGHT = 10;
    
    /** Default speed of the ball */
    private static final int DEFAULT_SPEED = 2;

    /**
     * Default constructor for Ball.
     */
    public Ball() {
        this.x = 0;
        this.y = 0;
        this.velocityX = DEFAULT_SPEED;
        this.velocityY = DEFAULT_SPEED;
    }

    /**
     * Sets the position of the ball.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param velocityX the velocity in x direction
     * @param velocityY the velocity in y direction
     */
    public void setVelocity(int velocityX, int velocityY) {
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the ball.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the ball.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Gets the velocity in x direction.
     *
     * @return the velocity in x direction
     */
    public int getVelocityX() {
        return velocityX;
    }

    /**
     * Gets the velocity in y direction.
     *
     * @return the velocity in y direction
     */
    public int getVelocityY() {
        return velocityY;
    }

    /**
     * Moves the ball by updating its position based on velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Bounces the ball by reversing its velocity.
     */
    public void bounce() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Checks if the ball collides with another object.
     *
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + WIDTH > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + HEIGHT > brick.getY();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + WIDTH > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + HEIGHT > paddle.getY();
        }
        return false;
    }
}