/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Radius of the ball */
    private int radius;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /**
     * Constructor for the Ball class.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param radius radius of the ball
     * @param dx     initial x velocity
     * @param dy     initial y velocity
     */
    public Ball(int x, int y, int radius, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method would typically be called in the game loop.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Reverses the ball's horizontal velocity.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Reverses the ball's vertical velocity.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Resets the ball to its starting position.
     */
    public void resetPosition() {
        // Reset to initial position (assuming these are defined in Game class)
        // In a real implementation, we'd need access to Game's constants
        // For now, we'll use hardcoded values matching Game.java
        this.x = 400; // WINDOW_WIDTH / 2
        this.y = 300; // WINDOW_HEIGHT / 2
        this.dx = 3.0; // BALL_SPEED
        this.dy = -3.0; // -BALL_SPEED
    }
    
    /**
     * Sets new velocity values for the ball.
     *
     * @param dx new x velocity
     * @param dy new y velocity
     */
    public void setVelocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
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
        return radius;
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        int closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        int distanceX = x - closestX;
        int distanceY = y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared <= (radius * radius);
    }
}