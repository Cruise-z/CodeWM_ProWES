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
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param radius radius of the ball
     * @param dx     initial x velocity
     * @param dy     initial y velocity
     */
    public Ball(int x, int y, int radius, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method would typically be called in the game loop.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Reverses the ball's horizontal velocity.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Reverses the ball's vertical velocity.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Gets the x coordinate of the ball.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Sets the x coordinate of the ball.
     * 
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the y coordinate of the ball.
     * 
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Gets the radius of the ball.
     * 
     * @return radius
     */
    public int getRadius() {
        return radius;
    }
    
    /**
     * Gets the x velocity of the ball.
     * 
     * @return x velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Sets the x velocity of the ball.
     * 
     * @param dx new x velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     * 
     * @return y velocity
     */
    public double getDy() {
        return dy;
    }
    
    /**
     * Sets the y velocity of the ball.
     * 
     * @param dy new y velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
    }
}