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
    
    /** Speed of the ball. */
    private static final int SPEED = 3;
    
    /** Game area width (used for boundary checking). */
    private static final int GAME_WIDTH = 800;
    
    /** Game area height (used for boundary checking). */
    private static final int GAME_HEIGHT = 600;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with default velocity.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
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
     * Makes the ball bounce off a horizontal surface (e.g., ceiling or floor).
     * Reverses the vertical component of the ball's velocity.
     */
    public void bounceVertical() {
        dy = -dy;
    }
    
    /**
     * Makes the ball bounce off a vertical surface (e.g., walls).
     * Reverses the horizontal component of the ball's velocity.
     */
    public void bounceHorizontal() {
        dx = -dx;
    }
    
    /**
     * Sets the direction of the ball's movement.
     *
     * @param dx the horizontal direction (-1 for left, 0 for none, 1 for right)
     * @param dy the vertical direction (-1 for up, 0 for none, 1 for down)
     */
    public void setDirection(int dx, int dy) {
        this.dx = dx * SPEED;
        this.dy = dy * SPEED;
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x the x coordinate to reset to
     * @param y the y coordinate to reset to
     */
    public void reset(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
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
}