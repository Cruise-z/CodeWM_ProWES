/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** Velocity in the x direction. */
    private int velocityX;
    
    /** Velocity in the y direction. */
    private int velocityY;
    
    /** Width of the ball. */
    private static final int BALL_WIDTH = 20;
    
    /** Height of the ball. */
    private static final int BALL_HEIGHT = 20;
    
    /** Default speed of the ball. */
    private static final int BALL_SPEED = 5;

    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityX = BALL_SPEED;
        this.velocityY = -BALL_SPEED;
    }

    /**
     * Moves the ball by its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Bounces the ball off a surface by reversing the y velocity.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Bounces the ball off a surface by reversing the x velocity.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }

    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        return this.x < other.getX() + other.getWidth() &&
               this.x + BALL_WIDTH > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + BALL_HEIGHT > other.getY();
    }

    /**
     * Resets the ball to the specified position.
     *
     * @param x the x coordinate to reset to
     * @param y the y coordinate to reset to
     */
    public void reset(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityX = BALL_SPEED;
        this.velocityY = -BALL_SPEED;
    }

    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the width of the ball.
     *
     * @return the width
     */
    public int getWidth() {
        return BALL_WIDTH;
    }

    /**
     * Gets the height of the ball.
     *
     * @return the height
     */
    public int getHeight() {
        return BALL_HEIGHT;
    }
}