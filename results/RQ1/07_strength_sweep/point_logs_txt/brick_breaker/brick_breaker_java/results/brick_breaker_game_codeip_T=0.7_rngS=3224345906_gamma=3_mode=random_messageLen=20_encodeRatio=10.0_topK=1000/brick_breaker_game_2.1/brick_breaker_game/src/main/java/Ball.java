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
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Width of the ball (diameter) */
    private static final int WIDTH = RADIUS * 2;
    
    /** Height of the ball (diameter) */
    private static final int HEIGHT = RADIUS * 2;

    /**
     * Default constructor for Ball.
     */
    public Ball() {
        this.x = 0;
        this.y = 0;
        this.velocityX = 0;
        this.velocityY = 0;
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
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return RADIUS;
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
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Bounces the ball off surfaces by reversing its velocity.
     */
    public void bounce() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (x + RADIUS > brick.getX() && 
                    x - RADIUS < brick.getX() + brick.getWidth() &&
                    y + RADIUS > brick.getY() && 
                    y - RADIUS < brick.getY() + brick.getHeight());
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (x + RADIUS > paddle.getX() && 
                    x - RADIUS < paddle.getX() + paddle.getWidth() &&
                    y + RADIUS > paddle.getY() && 
                    y - RADIUS < paddle.getY() + paddle.getHeight());
        }
        return false;
    }
}