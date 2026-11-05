/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Width of the ball. */
    private static final int WIDTH = 10;
    
    /** Height of the ball. */
    private static final int HEIGHT = 10;
    
    /** Default speed of the ball. */
    private static final int SPEED = 3;
    
    /**
     * Constructor to initialize the ball at a given position.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * In a full implementation, this would be called repeatedly in a game loop.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * This changes the direction of the ball's movement.
     */
    public void bounce() {
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball collides with another object.
     *
     * @param other the object to check collision with
     * @return true if the ball collides with the other object, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x < brick.getX() + brick.getWidth() &&
                   this.x + this.WIDTH > brick.getX() &&
                   this.y < brick.getY() + brick.getHeight() &&
                   this.y + this.HEIGHT > brick.getY();
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x < paddle.getX() + paddle.getWidth() &&
                   this.x + this.WIDTH > paddle.getX() &&
                   this.y < paddle.getY() + paddle.getHeight() &&
                   this.y + this.HEIGHT > paddle.getY();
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
     * Gets the x velocity of the ball.
     *
     * @return the x velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx the new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     *
     * @return the y velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the y velocity of the ball.
     *
     * @param dy the new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Gets the width of the ball.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}