/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** X velocity of the ball */
    private int dx;
    
    /** Y velocity of the ball */
    private int dy;
    
    /** Radius of the ball */
    private static final int RADIUS = 10;
    
    /**
     * Constructor for Ball class.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed; // Start moving upwards
    }
    
    /**
     * Moves the ball.
     * This method updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball horizontally.
     * Reverses the x velocity of the ball.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Bounces the ball vertically.
     * Reverses the y velocity of the ball.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Resets the ball position.
     * Sets the ball back to the center of the screen.
     *
     * @param x new x coordinate
     * @param y new y coordinate
     */
    public void resetPosition(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = Math.abs(this.dx); // Ensure horizontal movement
        this.dy = -Math.abs(this.dy); // Ensure upward movement
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return RADIUS;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * This is a simple circle-rectangle intersection check.
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Get the closest point on the rectangle to the circle
        int closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the circle's center and this closest point
        int distanceX = this.x - closestX;
        int distanceY = this.y - closestY;
        
        // If the distance is less than the radius, they're colliding
        return (distanceX * distanceX + distanceY * distanceY) < (RADIUS * RADIUS);
    }
}