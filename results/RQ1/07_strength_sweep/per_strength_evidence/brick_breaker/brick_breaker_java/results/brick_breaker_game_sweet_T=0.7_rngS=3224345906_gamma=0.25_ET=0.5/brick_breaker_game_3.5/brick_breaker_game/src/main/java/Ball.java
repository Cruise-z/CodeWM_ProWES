/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 * The ball moves and bounces off walls, bricks, and the paddle.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private int x;
    
    /** Y coordinate of the ball's center. */
    private int y;
    
    /** Diameter of the ball. */
    private int diameter;
    
    /** Horizontal speed of the ball. */
    private int speedX;
    
    /** Vertical speed of the ball. */
    private int speedY;
    
    /** Default x coordinate for the ball. */
    private static final int DEFAULT_X = 400;
    
    /** Default y coordinate for the ball. */
    private static final int DEFAULT_Y = 300;
    
    /** Default diameter of the ball. */
    private static final int DEFAULT_DIAMETER = 20;
    
    /** Default horizontal speed of the ball. */
    private static final int DEFAULT_SPEED_X = 3;
    
    /** Default vertical speed of the ball. */
    private static final int DEFAULT_SPEED_Y = -3;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.diameter = DEFAULT_DIAMETER;
        this.speedX = DEFAULT_SPEED_X;
        this.speedY = DEFAULT_SPEED_Y;
    }
    
    /**
     * Moves the ball based on its current position and speed.
     * This method updates the ball's position for each frame in the game loop.
     */
    public void move() {
        x += speedX;
        y += speedY;
    }
    
    /**
     * Makes the ball bounce off walls and objects.
     * Changes the direction of the ball when it hits a wall or object.
     */
    public void bounce() {
        // Simple bounce logic - reverse direction when hitting walls
        // In a real game, this would be more sophisticated
        speedX = -speedX;
        speedY = -speedY;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * This method is used to detect collisions between the ball and other game objects.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Simple rectangle intersection check
            return x + diameter/2 > brick.getX() && 
                   x - diameter/2 < brick.getX() + brick.getWidth() &&
                   y + diameter/2 > brick.getY() && 
                   y - diameter/2 < brick.getY() + brick.getHeight();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Simple rectangle intersection check
            return x + diameter/2 > paddle.getX() && 
                   x - diameter/2 < paddle.getX() + paddle.getWidth() &&
                   y + diameter/2 > paddle.getY() && 
                   y - diameter/2 < paddle.getY() + paddle.getHeight();
        }
        return false;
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
     * Gets the diameter of the ball.
     *
     * @return the diameter
     */
    public int getDiameter() {
        return diameter;
    }
    
    /**
     * Gets the horizontal speed of the ball.
     *
     * @return the horizontal speed
     */
    public int getSpeedX() {
        return speedX;
    }
    
    /**
     * Gets the vertical speed of the ball.
     *
     * @return the vertical speed
     */
    public int getSpeedY() {
        return speedY;
    }
}