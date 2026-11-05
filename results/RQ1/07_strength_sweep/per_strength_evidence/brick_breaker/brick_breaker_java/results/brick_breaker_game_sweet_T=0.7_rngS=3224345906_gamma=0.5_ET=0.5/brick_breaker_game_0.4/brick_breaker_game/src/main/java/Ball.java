/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /** Speed of the ball */
    private final double speed;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (angle)
        // For simplicity, we'll start with a downward direction
        this.dx = 0;
        this.dy = speed;
    }
    
    /**
     * Move the ball.
     * This method updates the ball's position based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounce the ball.
     * This method reverses the vertical direction of the ball's velocity.
     */
    public void bounce() {
        this.dy = -this.dy;
    }
    
    /**
     * Get the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return RADIUS;
    }
    
    /**
     * Get the x velocity of the ball.
     *
     * @return the x velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Get the y velocity of the ball.
     *
     * @return the y velocity
     */
    public double getDy() {
        return dy;
    }
}