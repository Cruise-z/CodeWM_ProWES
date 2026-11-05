/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Velocity of the ball in the x direction. */
    private double velocityX;
    
    /** Velocity of the ball in the y direction. */
    private double velocityY;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Constructor initializes the ball at the specified position with initial speed. */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.velocityX = speed;
        this.velocityY = speed;
    }
    
    /** Updates the ball's position based on its velocity. */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /** Makes the ball bounce off surfaces. */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            this.velocityX = -this.velocityX;
        } else if ("y".equals(axis)) {
            this.velocityY = -this.velocityY;
        }
    }
    
    /** Checks if the ball intersects with another object. */
    public boolean intersects(Paddle paddle) {
        return (this.x + RADIUS > paddle.getX() &&
                this.x - RADIUS < paddle.getX() + paddle.getWidth() &&
                this.y + RADIUS > paddle.getY() &&
                this.y - RADIUS < paddle.getY() + paddle.getHeight());
    }
    
    /** Checks if the ball intersects with a brick. */
    public boolean intersects(Brick brick) {
        return (this.x + RADIUS > brick.getX() &&
                this.x - RADIUS < brick.getX() + brick.getWidth() &&
                this.y + RADIUS > brick.getY() &&
                this.y - RADIUS < brick.getY() + brick.getHeight());
    }
    
    /** Gets the x coordinate of the ball. */
    public double getX() {
        return x;
    }
    
    /** Gets the y coordinate of the ball. */
    public double getY() {
        return y;
    }
    
    /** Gets the radius of the ball. */
    public int getRadius() {
        return RADIUS;
    }
}