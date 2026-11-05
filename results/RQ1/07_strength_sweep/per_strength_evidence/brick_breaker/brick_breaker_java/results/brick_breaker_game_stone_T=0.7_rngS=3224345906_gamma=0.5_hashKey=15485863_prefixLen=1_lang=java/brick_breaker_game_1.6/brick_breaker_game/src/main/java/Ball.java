/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, velocity, and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball's center. */
    private double x;
    
    /** The y-coordinate of the ball's center. */
    private double y;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The horizontal velocity of the ball. */
    private int dx;
    
    /** The vertical velocity of the ball. */
    private int dy;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default properties.
     */
    public Ball() {
        this.x = 0;
        this.y = 0;
        this.radius = 10;
        this.dx = 0;
        this.dy = 0;
    }

    /**
     * Sets the position of the ball.
     *
     * @param x the x-coordinate of the ball's center
     * @param y the y-coordinate of the ball's center
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param dx the horizontal velocity
     * @param dy the vertical velocity
     */
    public void setVelocity(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Gets the x-coordinate of the ball's center.
     *
     * @return the x-coordinate of the ball
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the ball's center.
     *
     * @return the y-coordinate of the ball
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return this.radius;
    }

    /**
     * Moves the ball based on its current velocity.
     * This updates the ball's position for the next frame.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Makes the ball bounce off surfaces by reversing its vertical velocity.
     * This simulates the ball bouncing off the top, bottom, or sides of the screen.
     */
    public void bounce() {
        this.dy = -this.dy;
    }
}