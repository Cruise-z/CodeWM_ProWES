/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and its bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Diameter of the ball. */
    private double size;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Speed factor for the ball movement. */
    private static final double SPEED_FACTOR = 1.0;
    
    /**
     * Constructor initializes the ball with given position and velocity.
     *
     * @param x      X coordinate of the ball's center
     * @param y      Y coordinate of the ball's center
     * @param dx     Horizontal velocity of the ball
     * @param dy     Vertical velocity of the ball
     */
    public Ball(double x, double y, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.size = 20; // Default size
        this.dx = dx * SPEED_FACTOR;
        this.dy = dy * SPEED_FACTOR;
    }
    
    /**
     * Moves the ball according to its current velocity.
     * This method updates the ball's position in the game loop.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Changes the direction of the ball when it bounces.
     * This method reverses the vertical velocity to simulate a bounce.
     */
    public void bounce() {
        dy = -dy;
    }
    
    /**
     * Checks if the ball collides with another object.
     *
     * @param other The object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple circle-rectangle collision detection
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (size / 2) * (size / 2);
    }
    
    /**
     * Gets the X coordinate of the ball's center.
     *
     * @return X coordinate of the ball's center
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball's center.
     *
     * @return Y coordinate of the ball's center
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the diameter of the ball.
     *
     * @return Diameter of the ball
     */
    public double getSize() {
        return size;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return Horizontal velocity of the ball
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return Vertical velocity of the ball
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
}