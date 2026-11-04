/**
 * Ball class represents the ball that bounces around the screen.
 * The ball moves and bounces off walls, paddle, and bricks.
 */
public class Ball {
    
    /** X coordinate of the ball's center. */
    private int x;
    
    /** Y coordinate of the ball's center. */
    private int y;
    
    /** Radius of the ball. */
    private int radius;
    
    /** Horizontal velocity of the ball. */
    private int dx;
    
    /** Vertical velocity of the ball. */
    private int dy;
    
    /**
     * Constructs a new Ball with the specified position, radius, and velocity.
     *
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param radius the radius of the ball
     * @param dx     the horizontal velocity of the ball
     * @param dy     the vertical velocity of the ball
     */
    public Ball(int x, int y, int radius, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Changes the ball's direction when it collides with a surface.
     * This method reverses the appropriate velocity component(s).
     */
    public void bounce() {
        // For a simple bounce, we just reverse the velocity
        // In a real implementation, this could be more complex
        dy = -dy;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        int closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        int distanceX = x - closestX;
        int distanceY = y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (radius * radius);
    }
    
    /**
     * Gets the x coordinate of the ball's center.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball's center.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return radius;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public int getDx() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public int getDy() {
        return dy;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx the new horizontal velocity
     */
    public void setDx(int dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy the new vertical velocity
     */
    public void setDy(int dy) {
        this.dy = dy;
    }
    
    /**
     * Sets the x coordinate of the ball's center.
     *
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the ball's center.
     *
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}