/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 10;
    
    /** Speed of the ball. */
    private static final double SPEED = 3.0;
    
    /** Angle of the ball's movement in radians. */
    private double angle;
    
    /** Horizontal velocity component. */
    private double dx;
    
    /** Vertical velocity component. */
    private double dy;
    
    /** Minimum X position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right boundary). */
    private static final int MAX_X = 800 - SIZE; // Assuming window width is 800
    
    /** Minimum Y position (top boundary). */
    private static final int MIN_Y = 0;
    
    /** Maximum Y position (bottom boundary). */
    private static final int MAX_Y = 600 - SIZE; // Assuming window height is 600
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with a default angle.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.angle = -Math.PI / 4; // Start moving upwards and to the right
        updateVelocity();
    }
    
    /**
     * Updates the ball's velocity components based on its angle.
     */
    private void updateVelocity() {
        this.dx = SPEED * Math.cos(angle);
        this.dy = SPEED * Math.sin(angle);
    }
    
    /**
     * Moves the ball according to its current velocity.
     * Updates the ball's position.
     */
    public void move() {
        this.x += dx;
        this.y += dy;
    }
    
    /**
     * Makes the ball bounce off a horizontal surface (e.g., top wall or brick).
     * Reverses the vertical velocity component.
     */
    public void bounceY() {
        this.dy = -dy;
        updateVelocity(); // Update velocity in case angle was modified
    }
    
    /**
     * Makes the ball bounce off a vertical surface (e.g., side walls).
     * Reverses the horizontal velocity component.
     */
    public void bounceX() {
        this.dx = -dx;
        updateVelocity(); // Update velocity in case angle was modified
    }
    
    /**
     * Sets the angle of the ball's movement.
     *
     * @param angle the new angle in radians
     */
    public void setAngle(double angle) {
        this.angle = angle;
        updateVelocity();
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (x + SIZE/2 > paddle.getX() && 
                    x - SIZE/2 < paddle.getX() + paddle.getWidth() &&
                    y + SIZE/2 > paddle.getY() && 
                    y - SIZE/2 < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (x + SIZE/2 > brick.getX() && 
                    x - SIZE/2 < brick.getX() + brick.getWidth() &&
                    y + SIZE/2 > brick.getY() && 
                    y - SIZE/2 < brick.getY() + brick.getHeight());
        }
        return false;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public double getY() {
        return this.y;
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