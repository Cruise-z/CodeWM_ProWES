/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** X component of the ball's direction. */
    private int directionX;
    
    /** Y component of the ball's direction. */
    private int directionY;
    
    /** Size of the ball. */
    private static final int BALL_SIZE = 20;
    
    /** Speed of the ball movement. */
    private static final int BALL_SPEED = 5;
    
    /**
     * Constructor initializes the ball at the specified position.
     *
     * @param x X coordinate of the ball's initial position
     * @param y Y coordinate of the ball's initial position
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.directionX = BALL_SPEED;
        this.directionY = -BALL_SPEED;
    }
    
    /**
     * Moves the ball according to its current direction and speed.
     */
    public void move() {
        this.x += directionX;
        this.y += directionY;
    }
    
    /**
     * Bounces the ball off surfaces by reversing its direction.
     */
    public void bounce() {
        this.directionY = -this.directionY;
    }
    
    /**
     * Checks if the ball collides with a given brick.
     *
     * @param brick The brick to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Brick brick) {
        return (x + BALL_SIZE > brick.getX() && 
                x < brick.getX() + brick.getWidth() &&
                y + BALL_SIZE > brick.getY() && 
                y < brick.getY() + brick.getHeight());
    }
    
    /**
     * Resets the ball's position to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400;
        this.y = 300;
        this.directionX = BALL_SPEED;
        this.directionY = -BALL_SPEED;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate of the ball
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate of the ball
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return Size of the ball
     */
    public int getSize() {
        return BALL_SIZE;
    }
    
    /**
     * Gets the X component of the ball's direction.
     *
     * @return X component of the ball's direction
     */
    public int getDirectionX() {
        return directionX;
    }
    
    /**
     * Gets the Y component of the ball's direction.
     *
     * @return Y component of the ball's direction
     */
    public int getDirectionY() {
        return directionY;
    }
    
    /**
     * Sets the X component of the ball's direction.
     *
     * @param directionX New X component of the ball's direction
     */
    public void setDirectionX(int directionX) {
        this.directionX = directionX;
    }
    
    /**
     * Sets the Y component of the ball's direction.
     *
     * @param directionY New Y component of the ball's direction
     */
    public void setDirectionY(int directionY) {
        this.directionY = directionY;
    }
}