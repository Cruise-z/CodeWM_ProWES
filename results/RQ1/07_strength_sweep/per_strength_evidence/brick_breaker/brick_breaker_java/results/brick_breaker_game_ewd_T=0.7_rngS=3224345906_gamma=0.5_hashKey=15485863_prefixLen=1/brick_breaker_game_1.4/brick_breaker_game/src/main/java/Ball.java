/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, velocity, and movement logic.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private int x;
    
    /** The y-coordinate of the ball's position. */
    private int y;
    
    /** The velocity of the ball in the x-direction. */
    private int velocityX;
    
    /** The velocity of the ball in the y-direction. */
    private int velocityY;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The width of the ball. */
    private int width;
    
    /** The height of the ball. */
    private int height;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default properties.
     */
    public Ball() {
        this.x = 400;
        this.y = 300;
        this.velocityX = 2;
        this.velocityY = -2;
        this.radius = 10;
        this.width = 20;
        this.height = 20;
    }

    /**
     * Moves the ball based on its current velocity.
     * This method updates the ball's position.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Changes the ball's horizontal velocity direction.
     * This simulates bouncing off vertical walls.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }

    /**
     * Changes the ball's vertical velocity direction.
     * This simulates bouncing off horizontal walls or the paddle.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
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
     * Checks if the ball intersects with another object.
     * This method determines if the ball collides with another game object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Paddle paddle) {
        return this.x < paddle.getX() + paddle.getWidth() &&
               this.x + this.width > paddle.getX() &&
               this.y < paddle.getY() + paddle.getHeight() &&
               this.y + this.height > paddle.getY();
    }

    /**
     * Checks if the ball intersects with a brick.
     * This method determines if the ball collides with a brick.
     *
     * @param brick the brick to check intersection with
     * @return true if the ball intersects with the brick, false otherwise
     */
    public boolean intersects(Brick brick) {
        return this.x < brick.getX() + brick.getWidth() &&
               this.x + this.width > brick.getX() &&
               this.y < brick.getY() + brick.getHeight() &&
               this.y + this.height > brick.getY();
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
     * Gets the width of the ball.
     *
     * @return the width of the ball
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the ball.
     *
     * @return the height of the ball
     */
    public int getHeight() {
        return this.height;
    }
}