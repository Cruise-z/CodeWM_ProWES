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
    private static final int MOVE_SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = MOVE_SPEED;
        this.dy = -MOVE_SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off surfaces.
     * 
     * @param horizontal true if bouncing off a horizontal surface (wall), false if vertical (paddle/brick)
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            // Horizontal bounce (side walls)
            dx = -dx;
        } else {
            // Vertical bounce (top wall, paddle, or brick)
            dy = -dy;
        }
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
        
        return (x + SIZE > other.getX() && 
                x < other.getX() + other.getWidth() && 
                y + SIZE > other.getY() && 
                y < other.getY() + other.getHeight());
    }
    
    /**
     * Gets the x coordinate of the ball.
     * 
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * 
     * @return y coordinate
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
    
    /**
     * Gets the width of the ball.
     * 
     * @return width (same as size for a square ball)
     */
    public int getWidth() {
        return SIZE;
    }
    
    /**
     * Gets the height of the ball.
     * 
     * @return height (same as size for a square ball)
     */
    public int getHeight() {
        return SIZE;
    }
}