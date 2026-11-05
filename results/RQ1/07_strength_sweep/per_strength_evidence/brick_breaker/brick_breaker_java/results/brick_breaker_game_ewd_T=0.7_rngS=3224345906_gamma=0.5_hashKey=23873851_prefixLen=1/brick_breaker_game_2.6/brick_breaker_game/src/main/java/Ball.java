/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing logic.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Diameter of the ball. */
    private static final int SIZE = 20;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Speed at which the ball moves. */
    private static final int SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with random initial direction.
     *
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction (ensure it moves upwards)
        this.dx = (Math.random() * 2 - 1) * SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the direction of the ball based on the collision type.
     *
     * @param direction the direction of the bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            this.dx = -this.dx;
        } else if ("vertical".equals(direction)) {
            this.dy = -this.dy;
        }
    }
    
    /**
     * Checks if the ball collides with another object.
     *
     * @param other the object to check collision with
     * @return true if there is a collision, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x < brick.getX() + brick.getWidth() &&
                    this.x + SIZE > brick.getX() &&
                    this.y < brick.getY() + brick.getHeight() &&
                    this.y + SIZE > brick.getY());
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x < paddle.getX() + paddle.getWidth() &&
                    this.x + SIZE > paddle.getX() &&
                    this.y < paddle.getY() + paddle.getHeight() &&
                    this.y + SIZE > paddle.getY());
        }
        return false;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
}