/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing logic.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 20;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Speed of the ball. */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with a default velocity.
     *
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's position in the game world.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Changes the ball's horizontal velocity direction.
     * Used when the ball bounces off a wall or paddle.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     * Used when the ball bounces off a wall or paddle.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Sets the angle of the ball's trajectory.
     * This affects the ball's horizontal velocity component.
     *
     * @param angle the angle to set (normalized between -0.5 and 0.5)
     */
    public void setAngle(double angle) {
        // Normalize angle to prevent extreme angles
        if (angle > 0.5) angle = 0.5;
        if (angle < -0.5) angle = -0.5;
        
        // Update x velocity based on angle while maintaining speed
        double newDx = angle * SPEED;
        // Keep the same absolute speed but adjust direction
        double speed = Math.sqrt(dx * dx + dy * dy);
        if (speed > 0) {
            dx = newDx;
            dy = -Math.sqrt(speed * speed - dx * dx);
        }
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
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
     * Checks if the ball intersects with another object.
     * This is a simplified intersection check for demonstration purposes.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        // This is a simplified implementation
        // In a full implementation, this would check actual bounding box intersection
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + SIZE/2 > paddle.getX() && 
                   x - SIZE/2 < paddle.getX() + paddle.getWidth() &&
                   y + SIZE/2 > paddle.getY() && 
                   y - SIZE/2 < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x + SIZE/2 > brick.getX() && 
                   x - SIZE/2 < brick.getX() + brick.getWidth() &&
                   y + SIZE/2 > brick.getY() && 
                   y - SIZE/2 < brick.getY() + brick.getHeight();
        }
        return false;
    }
}