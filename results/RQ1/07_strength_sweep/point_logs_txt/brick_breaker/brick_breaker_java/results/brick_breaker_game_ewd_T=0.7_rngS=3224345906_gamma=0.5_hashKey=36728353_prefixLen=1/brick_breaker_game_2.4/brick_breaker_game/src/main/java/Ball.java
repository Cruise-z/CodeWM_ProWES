/**
 * Ball class represents the ball that bounces around the screen.
 * The ball moves according to its velocity and can bounce off walls, paddle, and bricks.
 */
public class Ball {
    
    /** Radius of the ball. */
    private final int radius;
    
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;
    
    /**
     * Constructs a new Ball with the specified properties.
     *
     * @param radius radius of the ball
     * @param x initial x position of the ball
     * @param y initial y position of the ball
     * @param dx initial x velocity of the ball
     * @param dy initial y velocity of the ball
     */
    public Ball(int radius, double x, double y, double dx, double dy) {
        this.radius = radius;
        this.x = x;
        this.y = y;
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
     * Bounces the ball off a horizontal surface (changes y velocity).
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Bounces the ball off a vertical surface (changes x velocity).
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Sets the x velocity of the ball.
     *
     * @param dx new x velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }
    
    /**
     * Resets the ball to its starting position.
     */
    public void resetPosition() {
        x = WINDOW_WIDTH / 2;
        y = WINDOW_HEIGHT / 2;
        dx = 3.0; // Reset to initial x velocity
        dy = -3.0; // Reset to initial y velocity
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (radius * radius);
    }
    
    /**
     * Gets the current x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius of the ball
     */
    public int getRadius() {
        return radius;
    }
}