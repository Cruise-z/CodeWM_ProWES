/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with the given speed.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method updates the ball's position in the game loop.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * This method reverses the appropriate velocity component(s) to simulate bouncing.
     */
    public void bounce() {
        // In a more complex implementation, this might handle different types of bounces
        // For now, we'll just reverse the Y velocity to simulate a bounce
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball collides with another object.
     * This method determines if the ball intersects with the given object.
     *
     * @param other the object to check collision with
     * @return true if the ball collides with the object, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Simple rectangle-circle collision detection
            double closestX = Math.max(brick.getX(), Math.min(x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(y, brick.getY() + brick.getHeight()));
            
            double distanceX = x - closestX;
            double distanceY = y - closestY;
            
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared < (RADIUS * RADIUS);
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Simple rectangle-circle collision detection
            double closestX = Math.max(paddle.getX(), Math.min(x, paddle.getX() + paddle.getWidth()));
            double closestY = Math.max(paddle.getY(), Math.min(y, paddle.getY() + paddle.getHeight()));
            
            double distanceX = x - closestX;
            double distanceY = y - closestY;
            
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared < (RADIUS * RADIUS);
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
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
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
     * Gets the y velocity of the ball.
     *
     * @return the y velocity
     */
    public double getDY() {
        return dy;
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
     * Sets the y velocity of the ball.
     *
     * @param dy the new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}