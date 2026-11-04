/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity in the x direction. */
    private double velocityX;
    
    /** Velocity in the y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int BALL_SPEED = 3;
    
    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = BALL_SPEED;
        this.velocityY = -BALL_SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Changes the ball's horizontal velocity direction.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Gets the current x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
    
    /**
     * Checks if the ball intersects with the given object.
     * This method assumes the other object has getX(), getY(), and getWidth()/getHeight() methods.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x + BALL_RADIUS >= paddle.getX() &&
                   this.x - BALL_RADIUS <= paddle.getX() + paddle.getWidth() &&
                   this.y + BALL_RADIUS >= paddle.getY() &&
                   this.y - BALL_RADIUS <= paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x + BALL_RADIUS >= brick.getX() &&
                   this.x - BALL_RADIUS <= brick.getX() + brick.getWidth() &&
                   this.y + BALL_RADIUS >= brick.getY() &&
                   this.y - BALL_RADIUS <= brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Resets the ball's position to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Center of 800px wide screen
        this.y = 300; // Center of 600px high screen
        this.velocityX = BALL_SPEED;
        this.velocityY = -BALL_SPEED;
    }
}