/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball. */
    private double x;
    
    /** Y coordinate of the ball. */
    private double y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Width of the ball. */
    private static final int WIDTH = 20;
    
    /** Height of the ball. */
    private static final int HEIGHT = 20;
    
    /** Radius of the ball. */
    private static final int RADIUS = WIDTH / 2;
    
    /**
     * Constructor to initialize the ball at a given position with initial velocity.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = 3.0; // Initial horizontal speed
        this.dy = -3.0; // Initial vertical speed (upwards)
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off surfaces by reversing its velocity.
     */
    public void bounce() {
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball collides with another object.
     *
     * @param other the object to check collision with
     * @return true if the ball collides with the object, false otherwise
     */
    public boolean collidesWith(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the object to the ball
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        // If the distance is less than the radius, they are colliding
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (RADIUS * RADIUS);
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
     * Sets the x coordinate of the ball.
     *
     * @param x the new x coordinate
     */
    public void setX(double x) {
        this.x = x;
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
     * Sets the y coordinate of the ball.
     *
     * @param y the new y coordinate
     */
    public void setY(double y) {
        this.y = y;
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
     * Sets the x velocity of the ball.
     *
     * @param dx the new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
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
     * Sets the y velocity of the ball.
     *
     * @param dy the new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Gets the width of the ball.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}