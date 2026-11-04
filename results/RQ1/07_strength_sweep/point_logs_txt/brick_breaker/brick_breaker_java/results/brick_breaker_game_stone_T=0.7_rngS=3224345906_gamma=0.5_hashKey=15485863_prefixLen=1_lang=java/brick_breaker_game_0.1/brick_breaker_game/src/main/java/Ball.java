/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** X velocity of the ball */
    private int dx;
    
    /** Y velocity of the ball */
    private int dy;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball */
    private static final int INITIAL_BALL_SPEED = 5;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = speed;
    }
    
    /**
     * Moves the ball according to its velocity.
     * This method would typically be called in the game loop to update ball position.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Handles bouncing off walls and objects.
     * Changes the direction of the ball when it hits a wall or object.
     */
    public void bounce() {
        // Bounce off left and right walls
        if (x - BALL_RADIUS <= 0 || x + BALL_RADIUS >= 800) {
            this.dx = -this.dx;
        }
        
        // Bounce off top wall
        if (y - BALL_RADIUS <= 0) {
            this.dy = -this.dy;
        }
        
        // Ball goes below the paddle (game over condition)
        if (y + BALL_RADIUS >= 600) {
            // Reset ball position
            this.x = 400;
            this.y = 300;
            this.dx = INITIAL_BALL_SPEED;
            this.dy = INITIAL_BALL_SPEED;
        }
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
            return (x + BALL_RADIUS >= brick.getX() && 
                    x - BALL_RADIUS <= brick.getX() + brick.getWidth() &&
                    y + BALL_RADIUS >= brick.getY() && 
                    y - BALL_RADIUS <= brick.getY() + brick.getHeight());
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (x + BALL_RADIUS >= paddle.getX() && 
                    x - BALL_RADIUS <= paddle.getX() + paddle.getWidth() &&
                    y + BALL_RADIUS >= paddle.getY() && 
                    y - BALL_RADIUS <= paddle.getY() + paddle.getHeight());
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius of the ball
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}