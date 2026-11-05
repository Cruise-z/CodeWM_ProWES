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
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /** Angle of the ball's movement in radians */
    private double angle;
    
    /** Speed of the ball */
    private static final double SPEED = 3.0;

    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with a default trajectory.
     *
     * @param x the initial X coordinate of the ball
     * @param y the initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.angle = Math.toRadians(45); // Start at 45 degrees
        this.dx = SPEED * Math.cos(angle);
        this.dy = -SPEED * Math.sin(angle); // Negative because Y increases downward
    }

    /**
     * Moves the ball according to its current velocity.
     * Updates the ball's position based on its horizontal and vertical velocities.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing its vertical velocity.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Makes the ball bounce off a surface by reversing its horizontal velocity.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Resets the ball to the center of the screen with a new random angle.
     */
    public void reset() {
        x = 400; // Center of the window
        y = 300; // Center of the window
        angle = Math.toRadians(45 + Math.random() * 90 - 45); // Random angle between 0 and 90 degrees
        dx = SPEED * Math.cos(angle);
        dy = -SPEED * Math.sin(angle);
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
     * Gets the current angle of the ball's movement.
     *
     * @return the angle in radians
     */
    public double getAngle() {
        return angle;
    }
    
    /**
     * Sets the angle of the ball's movement.
     *
     * @param angle the new angle in radians
     */
    public void setAngle(double angle) {
        this.angle = angle;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public double getDy() {
        return dy;
    }
}