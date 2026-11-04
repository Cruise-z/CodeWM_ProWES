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
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Default speed of the ball */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Constructor to initialize the ball at the specified position with default speed.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Ball(double x, double y) {
        this(x, y, DEFAULT_SPEED);
    }

    /**
     * Constructor to initialize the ball at the specified position with specified speed.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed; // Start moving upwards
    }

    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Handles bouncing of the ball off surfaces.
     * Reverses the appropriate velocity component(s) when bouncing.
     */
    public void bounce() {
        // Bounce off walls is handled in Game class
        // This method could be extended for more complex bouncing behavior
    }

    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection check
        return x < other.getX() + other.getWidth() &&
               x + SIZE > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + SIZE > other.getY();
    }

    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the size of the ball.
     *
     * @return size
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * Gets the x velocity of the ball.
     *
     * @return x velocity
     */
    public double getDX() {
        return dx;
    }

    /**
     * Gets the y velocity of the ball.
     *
     * @return y velocity
     */
    public double getDY() {
        return dy;
    }

    /**
     * Sets the x velocity of the ball.
     *
     * @param dx new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }

    /**
     * Sets the y velocity of the ball.
     *
     * @param dy new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}