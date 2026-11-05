/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private double directionX;
    
    /** Vertical velocity of the ball */
    private double directionY;
    
    /** Speed of the ball */
    private static final int SPEED = 3;

    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.directionX = 1.0; // Start moving to the right
        this.directionY = -1.0; // Start moving upward
    }

    /**
     * Moves the ball based on its current position and direction.
     * This method should be called every frame/update cycle.
     */
    public void move() {
        this.x += directionX * SPEED;
        this.y += directionY * SPEED;
    }

    /**
     * Bounces the ball off a surface.
     *
     * @param horizontal true if bouncing horizontally, false if bouncing vertically
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            directionX = -directionX;
        } else {
            directionY = -directionY;
        }
    }

    /**
     * Resets the ball to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Center of the window
        this.y = 300; // Center of the window
        this.directionX = 1.0; // Reset direction to right
        this.directionY = -1.0; // Reset direction to up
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
        
        // Simple rectangle intersection check
        return this.x < other.getX() + other.getWidth() &&
               this.x + SIZE > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + SIZE > other.getY();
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
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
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
     * Sets the horizontal direction of the ball.
     *
     * @param directionX the new horizontal direction
     */
    public void setDirectionX(double directionX) {
        this.directionX = directionX;
    }

    /**
     * Gets the width of the ball (for intersection checks).
     *
     * @return the width
     */
    public int getWidth() {
        return SIZE;
    }

    /**
     * Gets the height of the ball (for intersection checks).
     *
     * @return the height
     */
    public int getHeight() {
        return SIZE;
    }
}