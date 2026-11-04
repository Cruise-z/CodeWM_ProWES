/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 20;
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Default speed of the ball. */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x Initial x-coordinate of the ball
     * @param y Initial y-coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball according to its current velocity.
     * Updates the ball's position based on its speed.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce horizontally (change horizontal direction).
     */
    public void bounceHorizontal() {
        dx = -dx;
    }
    
    /**
     * Makes the ball bounce vertically (change vertical direction).
     */
    public void bounceVertical() {
        dy = -dy;
    }
    
    /**
     * Sets the direction of the ball based on where it hits the paddle.
     *
     * @param direction Direction factor (-0.5 to 0.5) representing where the ball hit the paddle
     */
    public void setDirection(double direction) {
        // Adjust the horizontal speed based on the hit position
        // The closer to the edge, the more extreme the angle
        dx = direction * SPEED * 2;
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x New x-coordinate to reset to
     * @param y New y-coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object (e.g., paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the rectangle to the ball's center
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the radius, they are colliding
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (SIZE / 2.0) * (SIZE / 2.0);
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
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
}