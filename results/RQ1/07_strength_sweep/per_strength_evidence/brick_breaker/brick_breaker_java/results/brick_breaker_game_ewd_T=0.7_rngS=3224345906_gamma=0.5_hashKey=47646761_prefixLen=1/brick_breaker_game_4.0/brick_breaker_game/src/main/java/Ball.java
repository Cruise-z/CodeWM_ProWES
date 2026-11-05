/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement, bouncing, and collision detection of the ball.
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
    
    /** Default speed of the ball */
    private static final double SPEED = 3.0;

    /**
     * Constructor for the Ball class.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }

    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Bounces the ball horizontally (reverses x velocity).
     */
    public void bounceX() {
        dx = -dx;
    }

    /**
     * Bounces the ball vertically (reverses y velocity).
     */
    public void bounceY() {
        dy = -dy;
    }

    /**
     * Sets the angle of the ball's movement.
     * 
     * @param angle the angle in degrees
     */
    public void setAngle(double angle) {
        // Convert angle to radians
        double rad = Math.toRadians(angle);
        // Calculate new velocities based on angle
        dx = SPEED * Math.cos(rad);
        dy = SPEED * Math.sin(rad);
    }

    /**
     * Resets the ball to the center of the screen.
     */
    public void reset() {
        x = 400; // Center of the window
        y = 300; // Center of the window
        dx = SPEED;
        dy = -SPEED;
    }

    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection
        return x < other.getX() + other.getWidth() &&
               x + SIZE > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + SIZE > other.getY();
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
     * Gets the size of the ball.
     *
     * @return size
     */
    public int getSize() {
        return SIZE;
    }
}