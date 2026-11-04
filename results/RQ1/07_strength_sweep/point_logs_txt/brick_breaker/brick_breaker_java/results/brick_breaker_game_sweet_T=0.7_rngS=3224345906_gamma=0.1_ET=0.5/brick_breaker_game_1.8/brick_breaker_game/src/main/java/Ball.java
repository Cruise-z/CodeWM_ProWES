/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** Velocity in X direction. */
    private int velocityX;
    
    /** Velocity in Y direction. */
    private int velocityY;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int BALL_SPEED = 5;

    /**
     * Constructor to initialize the ball at a given position.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(int x, int y) {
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
     * Bounces the ball off a surface.
     * 
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            this.velocityX = -this.velocityX;
        } else if ("y".equals(direction)) {
            this.velocityY = -this.velocityY;
        }
    }

    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + BALL_RADIUS > paddle.getX() && 
                    this.x - BALL_RADIUS < paddle.getX() + paddle.getWidth() &&
                    this.y + BALL_RADIUS > paddle.getY() && 
                    this.y - BALL_RADIUS < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + BALL_RADIUS > brick.getX() && 
                    this.x - BALL_RADIUS < brick.getX() + brick.getWidth() &&
                    this.y + BALL_RADIUS > brick.getY() && 
                    this.y - BALL_RADIUS < brick.getY() + brick.getHeight());
        }
        return false;
    }

    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}