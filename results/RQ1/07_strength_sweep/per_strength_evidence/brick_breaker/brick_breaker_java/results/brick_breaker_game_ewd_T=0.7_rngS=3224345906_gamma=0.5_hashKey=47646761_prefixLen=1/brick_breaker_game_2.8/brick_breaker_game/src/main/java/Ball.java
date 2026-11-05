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
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /** Speed at which the ball moves */
    private static final int SPEED = 3;
    
    /**
     * Constructor to initialize the ball at the specified position.
     *
     * @param x the x-coordinate of the ball
     * @param y the y-coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     *
     * @param horizontal true if bouncing off a horizontal surface (left/right walls),
     *                   false if bouncing off a vertical surface (top/bottom walls or paddle)
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            this.dx = -this.dx;
        } else {
            this.dy = -this.dy;
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        return (this.x < other.getX() + other.getWidth() &&
                this.x + SIZE > other.getX() &&
                this.y < other.getY() + other.getHeight() &&
                this.y + SIZE > other.getY());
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
    
    /**
     * Gets the width of the ball.
     *
     * @return the width (same as size for a square ball)
     */
    public int getWidth() {
        return SIZE;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return the height (same as size for a square ball)
     */
    public int getHeight() {
        return SIZE;
    }
}