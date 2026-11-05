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
    
    /** Creates a new Ball instance.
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
     * Moves the ball according to its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface by reversing its y velocity.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Bounces the ball off a surface by reversing its x velocity.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Resets the ball to its starting position.
     */
    public void resetPosition() {
        // Reset to initial position
        x = 400; // BALL_START_X
        y = 300; // BALL_START_Y
        // Reset velocity
        dx = 3.0; // BALL_DX
        dy = -3.0; // BALL_DY
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection
        int closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        int distanceX = x - closestX;
        int distanceY = y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared <= (radius * radius);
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
     * Gets the x velocity of the ball.
     * 
     * @return x velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     * 
     * @return y velocity
     */
    public double getDy() {
        return dy;
    }
}