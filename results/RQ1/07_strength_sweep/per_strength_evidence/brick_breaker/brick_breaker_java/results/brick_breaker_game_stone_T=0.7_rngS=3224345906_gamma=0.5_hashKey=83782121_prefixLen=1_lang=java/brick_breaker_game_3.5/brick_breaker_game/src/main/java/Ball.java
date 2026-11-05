/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and its bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 10;
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default speed.
     *
     * @param x x-coordinate of the ball's starting position
     * @param y y-coordinate of the ball's starting position
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
    }
    
    /**
     * Moves the ball based on its current speed.
     * Updates the ball's position.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off surfaces.
     * Reverses the appropriate velocity component(s) to simulate bouncing.
     */
    public void bounce() {
        // For now, this method does nothing as bouncing is handled in Game.update()
        // This could be extended to handle more complex bouncing logic
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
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
    
    /**
     * Gets the horizontal speed of the ball.
     *
     * @return the horizontal speed
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the vertical speed of the ball.
     *
     * @return the vertical speed
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the horizontal speed of the ball.
     *
     * @param dx the new horizontal speed
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical speed of the ball.
     *
     * @param dy the new vertical speed
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Sets the x-coordinate of the ball.
     *
     * @param x the new x-coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Sets the y-coordinate of the ball.
     *
     * @param y the new y-coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
}