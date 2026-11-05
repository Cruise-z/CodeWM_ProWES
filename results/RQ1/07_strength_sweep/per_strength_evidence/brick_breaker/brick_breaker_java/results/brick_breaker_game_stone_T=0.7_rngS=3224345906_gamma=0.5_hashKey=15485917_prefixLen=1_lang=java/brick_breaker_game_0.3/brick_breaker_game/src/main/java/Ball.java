/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private double size;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /**
     * Constructor to initialize the ball with given parameters.
     *
     * @param x      X coordinate of the ball
     * @param y      Y coordinate of the ball
     * @param size   Size of the ball
     * @param dx     Horizontal velocity of the ball
     * @param dy     Vertical velocity of the ball
     */
    public Ball(double x, double y, double size, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Move the ball based on its current velocity.
     * This method updates the ball's position.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Handle bouncing behavior of the ball.
     * This method reverses the appropriate velocity component when the ball hits a boundary.
     */
    public void bounce() {
        // In a real implementation, this would be called from Game.update()
        // For now, we'll leave it empty as the bouncing logic is handled in Game.handleBallBouncing()
    }
    
    /**
     * Check if the ball intersects with another object.
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection check
        return x < other.getX() + other.getWidth() &&
               x + size > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + size > other.getY();
    }
    
    /**
     * Get the X coordinate of the ball.
     *
     * @return X coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the Y coordinate of the ball.
     *
     * @return Y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the size of the ball.
     *
     * @return Size of the ball
     */
    public double getSize() {
        return size;
    }
    
    /**
     * Get the horizontal velocity of the ball.
     *
     * @return Horizontal velocity of the ball
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Get the vertical velocity of the ball.
     *
     * @return Vertical velocity of the ball
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Set the X coordinate of the ball.
     *
     * @param x New X coordinate of the ball
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Set the Y coordinate of the ball.
     *
     * @param y New Y coordinate of the ball
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Set the horizontal velocity of the ball.
     *
     * @param dx New horizontal velocity of the ball
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Set the vertical velocity of the ball.
     *
     * @param dy New vertical velocity of the ball
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
}