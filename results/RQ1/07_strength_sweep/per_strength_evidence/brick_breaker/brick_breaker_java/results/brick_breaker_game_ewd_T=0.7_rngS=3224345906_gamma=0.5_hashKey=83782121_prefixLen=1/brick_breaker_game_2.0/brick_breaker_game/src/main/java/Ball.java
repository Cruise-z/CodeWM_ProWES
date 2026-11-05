/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and collision detection.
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
    private static final double SPEED = 3.0;
    
    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the initial X coordinate
     * @param y the initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        // Initialize with a random direction
        this.dx = SPEED * (Math.random() > 0.5 ? 1 : -1);
        this.dy = -SPEED;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the ball's direction based on collision.
     *
     * @param horizontal true if the collision was horizontal, false if vertical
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
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x + SIZE/2 > paddle.getX() && 
                   this.x - SIZE/2 < paddle.getX() + paddle.getWidth() &&
                   this.y + SIZE/2 > paddle.getY() && 
                   this.y - SIZE/2 < paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x + SIZE/2 > brick.getX() && 
                   this.x - SIZE/2 < brick.getX() + brick.getWidth() &&
                   this.y + SIZE/2 > brick.getY() && 
                   this.y - SIZE/2 < brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return this.y;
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