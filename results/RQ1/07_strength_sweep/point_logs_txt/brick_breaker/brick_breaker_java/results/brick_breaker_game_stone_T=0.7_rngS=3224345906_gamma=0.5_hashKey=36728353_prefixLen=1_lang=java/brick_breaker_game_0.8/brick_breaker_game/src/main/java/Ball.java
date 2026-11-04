/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Radius of the ball */
    private int radius;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param radius radius of the ball
     * @param dx     initial X velocity
     * @param dy     initial Y velocity
     */
    public Ball(int x, int y, int radius, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Reverses the X direction of the ball's velocity.
     */
    public void reverseXDirection() {
        this.dx = -this.dx;
    }
    
    /**
     * Reverses the Y direction of the ball's velocity.
     */
    public void reverseYDirection() {
        this.dy = -this.dy;
    }
    
    /**
     * Sets the X velocity of the ball.
     *
     * @param dx new X velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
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
        return this.radius;
    }
}