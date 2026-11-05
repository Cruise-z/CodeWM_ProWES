/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing physics of the ball.
 */
public class Ball {
    
    /** X coordinate of the ball. */
    private double x;
    
    /** Y coordinate of the ball. */
    private double y;
    
    /** Radius of the ball. */
    private int radius;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /**
     * Constructs a new Ball with the specified position, radius, and velocity.
     *
     * @param x      the x coordinate of the ball
     * @param y      the y coordinate of the ball
     * @param radius the radius of the ball
     * @param dx     the x velocity of the ball
     * @param dy     the y velocity of the ball
     */
    public Ball(double x, double y, int radius, double dx, double dy) {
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
     * Changes the direction of the ball when it bounces.
     * This method is called when the ball collides with a surface.
     */
    public void bounce() {
        // In a more complex implementation, this could handle different types of bounces
        // For now, it's a placeholder that could be extended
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
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return radius;
    }
    
    /**
     * Gets the x velocity of the ball.
     *
     * @return the x velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     *
     * @return the y velocity
     */
    public double getDy() {
        return dy;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx the new x velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     *
     * @param dy the new y velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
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
     * Sets the y coordinate of the ball.
     *
     * @param y the new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
}