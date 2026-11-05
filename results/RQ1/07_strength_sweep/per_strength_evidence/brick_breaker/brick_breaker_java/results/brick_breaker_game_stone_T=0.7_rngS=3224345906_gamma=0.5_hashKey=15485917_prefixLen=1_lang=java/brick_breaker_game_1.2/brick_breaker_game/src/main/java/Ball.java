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
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Game area width. */
    private static final int GAME_WIDTH = 800;
    
    /** Game area height. */
    private static final int GAME_HEIGHT = 600;

    /**
     * Constructor for the Ball class.
     *
     * @param x Initial x coordinate of the ball
     * @param y Initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = 2.0; // Initial horizontal speed
        this.dy = -2.0; // Initial vertical speed (upward)
    }

    /**
     * Moves the ball according to its velocity.
     * Updates the ball's position based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Makes the ball bounce off a horizontal surface (like the top wall or bricks).
     * Reverses the vertical velocity component.
     */
    public void bounceHorizontal() {
        dx = -dx;
    }

    /**
     * Makes the ball bounce off a vertical surface (like the side walls).
     * Reverses the horizontal velocity component.
     */
    public void bounceVertical() {
        dy = -dy;
    }

    /**
     * Sets the direction of the ball.
     *
     * @param dx Horizontal direction (-1 for left, 0 for none, 1 for right)
     * @param dy Vertical direction (-1 for up, 0 for none, 1 for down)
     */
    public void setDirection(int dx, int dy) {
        this.dx = dx * 2.0;
        this.dy = dy * 2.0;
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
        
        // Calculate the distance between centers
        double centerX = x;
        double centerY = y;
        double otherCenterX = other.getX() + other.getWidth() / 2.0;
        double otherCenterY = other.getY() + other.getHeight() / 2.0;
        
        double distanceX = Math.abs(centerX - otherCenterX);
        double distanceY = Math.abs(centerY - otherCenterY);
        
        // Calculate half sizes
        double halfWidth = SIZE / 2.0;
        double halfHeight = SIZE / 2.0;
        double otherHalfWidth = other.getWidth() / 2.0;
        double otherHalfHeight = other.getHeight() / 2.0;
        
        // Check for overlap
        return distanceX < (halfWidth + otherHalfWidth) && 
               distanceY < (halfHeight + otherHalfHeight);
    }

    /**
     * Resets the ball to the center of the screen.
     *
     * @param x New x coordinate
     * @param y New y coordinate
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = 2.0;
        this.dy = -2.0;
    }

    /**
     * Gets the current x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the ball.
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
}