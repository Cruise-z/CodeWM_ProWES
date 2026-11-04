/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /**
     * Constructs a new Ball at the specified position with initial velocity.
     *
     * @param x X coordinate of the ball's center
     * @param y Y coordinate of the ball's center
     * @param speed Initial speed of the ball
     */
    public Ball(double x, double y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Changes the ball's direction when it bounces off a surface.
     * This method reverses the appropriate velocity component(s).
     */
    public void bounce() {
        dy = -dy;
    }
    
    /**
     * Gets the current X coordinate of the ball's center.
     *
     * @return X coordinate of the ball's center
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the ball's center.
     *
     * @return Y coordinate of the ball's center
     */
    public double getY() {
        return y;
    }
    
    /**
     * Sets the X coordinate of the ball's center.
     *
     * @param x New X coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Sets the Y coordinate of the ball's center.
     *
     * @param y New Y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return Horizontal velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return Vertical velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx New horizontal velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy New vertical velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return Radius of the ball
     */
    public int getRadius() {
        return RADIUS;
    }
}