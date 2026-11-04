/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball */
    private int x;
    
    /** The y-coordinate of the ball */
    private int y;
    
    /** The radius of the ball */
    private static final int RADIUS = 10;
    
    /** The speed of the ball in the x direction */
    private int speedX;
    
    /** The speed of the ball in the y direction */
    private int speedY;
    
    /** The default speed of the ball */
    private static final int DEFAULT_SPEED = 5;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.speedX = DEFAULT_SPEED;
        this.speedY = DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball.
     * This method updates the ball's position based on its current velocity.
     * In a real implementation, this would be called from the game loop.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }
    
    /**
     * Bounces the ball off a surface.
     * This method reverses the ball's velocity in the specified direction.
     * 
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            this.speedX = -this.speedX;
        } else if ("y".equals(direction)) {
            this.speedY = -this.speedY;
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x + RADIUS > paddle.getX() && 
                   this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                   this.y + RADIUS > paddle.getY() && 
                   this.y - RADIUS < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x + RADIUS > brick.getX() && 
                   this.x - RADIUS < brick.getX() + brick.getWidth() &&
                   this.y + RADIUS > brick.getY() && 
                   this.y - RADIUS < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x-coordinate of the ball.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     * 
     * @return the radius
     */
    public int getRadius() {
        return this.RADIUS;
    }
}