/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing physics of the ball.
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
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the direction of the ball when it collides with a surface.
     * This method modifies the ball's velocity to simulate bouncing.
     */
    public void bounce() {
        this.dx = -this.dx;
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // For simplicity, assuming other objects are rectangles
        // and using a basic rectangle intersection algorithm
        int otherLeft = other.getX();
        int otherRight = other.getX() + other.getWidth();
        int otherTop = other.getY();
        int otherBottom = other.getY() + other.getHeight();
        
        int ballLeft = this.x - this.radius;
        int ballRight = this.x + this.radius;
        int ballTop = this.y - this.radius;
        int ballBottom = this.y + this.radius;
        
        return ballRight > otherLeft && 
               ballLeft < otherRight && 
               ballBottom > otherTop && 
               ballTop < otherBottom;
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