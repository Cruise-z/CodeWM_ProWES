/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private float x;
    
    /** Y coordinate of the ball's center. */
    private float y;
    
    /** Horizontal speed of the ball. */
    private float speedX;
    
    /** Vertical speed of the ball. */
    private float speedY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final int INITIAL_SPEED = 3;

    /**
     * Constructor for the Ball class.
     *
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     * @param initialSpeed initial speed of the ball
     */
    public Ball(float x, float y, int initialSpeed) {
        this.x = x;
        this.y = y;
        this.speedX = initialSpeed;
        this.speedY = initialSpeed;
    }

    /**
     * Moves the ball based on its current position and speed.
     * This method would typically be called in the game loop.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }
    
    /**
     * Bounces the ball horizontally (reverses x-direction).
     */
    public void bounceX() {
        this.speedX = -this.speedX;
    }
    
    /**
     * Bounces the ball vertically (reverses y-direction).
     */
    public void bounceY() {
        this.speedY = -this.speedY;
    }
    
    /**
     * Resets the ball's position to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Center of 800px wide screen
        this.y = 300; // Center of 600px high screen
        this.speedX = INITIAL_SPEED;
        this.speedY = INITIAL_SPEED;
    }
    
    /**
     * Sets the horizontal speed of the ball.
     *
     * @param speedX new horizontal speed
     */
    public void setSpeedX(float speedX) {
        this.speedX = speedX;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public float getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
     */
    public float getY() {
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
}