/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Diameter of the ball */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /** Speed of the ball */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = speed;
    }
    
    /**
     * Updates the ball position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the direction of the ball when it bounces.
     */
    public void bounce() {
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x < brick.getX() + brick.getWidth() &&
                   this.x + SIZE > brick.getX() &&
                   this.y < brick.getY() + brick.getHeight() &&
                   this.y + SIZE > brick.getY();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x < paddle.getX() + paddle.getWidth() &&
                   this.x + SIZE > paddle.getX() &&
                   this.y < paddle.getY() + paddle.getHeight() &&
                   this.y + SIZE > paddle.getY();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Sets the x coordinate of the ball.
     *
     * @param x the new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Sets the y coordinate of the ball.
     *
     * @param y the new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx the new horizontal velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public double getDy() {
        return dy;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy the new vertical velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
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