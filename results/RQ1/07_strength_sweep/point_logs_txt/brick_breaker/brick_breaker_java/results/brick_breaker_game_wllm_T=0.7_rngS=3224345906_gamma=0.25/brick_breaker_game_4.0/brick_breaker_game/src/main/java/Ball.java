/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing behavior, and collision detection.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private int x;
    
    /** The y-coordinate of the ball's position. */
    private int y;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The speed of the ball in the x-direction. */
    private int speedX;
    
    /** The speed of the ball in the y-direction. */
    private int speedY;
    
    /** The default x-coordinate of the ball. */
    private static final int DEFAULT_X = 300;
    
    /** The default y-coordinate of the ball. */
    private static final int DEFAULT_Y = 300;
    
    /** The default radius of the ball. */
    private static final int DEFAULT_RADIUS = 10;
    
    /** The default speed in the x-direction. */
    private static final int DEFAULT_SPEED_X = 3;
    
    /** The default speed in the y-direction. */
    private static final int DEFAULT_SPEED_Y = 3;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default properties.
     */
    public Ball() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.radius = DEFAULT_RADIUS;
        this.speedX = DEFAULT_SPEED_X;
        this.speedY = DEFAULT_SPEED_Y;
    }

    /**
     * Moves the ball by updating its position based on its speed.
     * This method updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Makes the ball bounce off surfaces.
     * This method reverses the ball's vertical direction when it hits a wall or the ceiling.
     */
    public void bounce() {
        this.speedY = -this.speedY;
    }

    /**
     * Resets the ball to its initial position.
     * This method sets the ball's position back to the default starting point.
     */
    public void resetPosition() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
    }

    /**
     * Checks if the ball collides with another object.
     * This method determines if the ball intersects with a given object based on their positions and dimensions.
     *
     * @param other the object to check collision with
     * @return true if the ball collides with the other object, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            int brickLeft = brick.getX();
            int brickRight = brick.getX() + brick.getWidth();
            int brickTop = brick.getY();
            int brickBottom = brick.getY() + brick.getHeight();
            
            int ballLeft = this.x - this.radius;
            int ballRight = this.x + this.radius;
            int ballTop = this.y - this.radius;
            int ballBottom = this.y + this.radius;
            
            return ballRight > brickLeft && 
                   ballLeft < brickRight && 
                   ballBottom > brickTop && 
                   ballTop < brickBottom;
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            int paddleLeft = paddle.getX();
            int paddleRight = paddle.getX() + paddle.getWidth();
            int paddleTop = paddle.getY();
            int paddleBottom = paddle.getY() + paddle.getHeight();
            
            int ballLeft = this.x - this.radius;
            int ballRight = this.x + this.radius;
            int ballTop = this.y - this.radius;
            int ballBottom = this.y + this.radius;
            
            return ballRight > paddleLeft && 
                   ballLeft < paddleRight && 
                   ballBottom > paddleTop && 
                   ballTop < paddleBottom;
        }
        return false;
    }

    /**
     * Gets the current x-coordinate of the ball.
     *
     * @return the x-coordinate of the ball
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y-coordinate of the ball.
     *
     * @return the y-coordinate of the ball
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return this.radius;
    }
}