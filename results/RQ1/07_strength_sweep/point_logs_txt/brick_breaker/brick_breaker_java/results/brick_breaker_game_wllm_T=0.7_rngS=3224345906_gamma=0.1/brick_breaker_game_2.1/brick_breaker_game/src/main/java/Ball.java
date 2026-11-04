/**
 * Ball class represents the ball that bounces around the screen.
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
    
    /** Diameter of the ball. */
    private static final int BALL_DIAMETER = 20;
    
    /** Default speed of the ball. */
    private static final int BALL_SPEED = 5;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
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
     * The direction parameter determines which axis to reverse.
     *
     * @param direction the axis to bounce ("x" or "y")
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
     * This is a simple circle-rectangle intersection test.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x >= paddle.getX() && 
                   this.x <= paddle.getX() + paddle.getWidth() &&
                   this.y >= paddle.getY() && 
                   this.y <= paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x >= brick.getX() && 
                   this.x <= brick.getX() + brick.getWidth() &&
                   this.y >= brick.getY() && 
                   this.y <= brick.getY() + brick.getHeight();
        }
        return false;
    }

    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the diameter of the ball.
     *
     * @return ball diameter
     */
    public int getDiameter() {
        return BALL_DIAMETER;
    }
}