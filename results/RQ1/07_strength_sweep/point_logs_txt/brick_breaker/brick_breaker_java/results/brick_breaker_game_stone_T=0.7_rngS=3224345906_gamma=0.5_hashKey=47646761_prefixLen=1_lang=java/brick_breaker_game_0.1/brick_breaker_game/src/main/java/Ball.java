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
    
    /** Initial speed of the ball */
    private static final double INITIAL_SPEED = 3.0;

    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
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
     * In a real implementation, this would be called in the game loop.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     */
    public void bounce() {
        // This method can be extended to handle more complex bouncing behavior
        // For now, we just reverse the Y velocity to simulate a bounce
        dy = -dy;
    }

    /**
     * Sets the X velocity of the ball.
     *
     * @param dx new X velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }

    /**
     * Sets the Y velocity of the ball.
     *
     * @param dy new Y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }

    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return RADIUS;
    }

    /**
     * Gets the X velocity of the ball.
     *
     * @return X velocity
     */
    public double getDX() {
        return dx;
    }

    /**
     * Gets the Y velocity of the ball.
     *
     * @return Y velocity
     */
    public double getDY() {
        return dy;
    }

    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
}