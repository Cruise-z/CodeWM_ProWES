/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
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
    
    /** Speed of the ball */
    private static final double BALL_SPEED = 3.0;
    
    /** Initial x position of the ball */
    private static final int BALL_START_X = 400;
    
    /** Initial y position of the ball */
    private static final int BALL_START_Y = 300;
    
    /** Initial x velocity of the ball */
    private static final double BALL_DX = BALL_SPEED;
    
    /** Initial y velocity of the ball */
    private static final double BALL_DY = -BALL_SPEED;
    
    /**
     * Constructs a new Ball with the specified position and velocity.
     *
     * @param x      the x coordinate of the ball
     * @param y      the y coordinate of the ball
     * @param radius the radius of the ball
     * @param dx     the x velocity of the ball
     * @param dy     the y velocity of the ball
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
     * Bounces the ball off a horizontal surface (e.g., ceiling or floor).
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Bounces the ball off a vertical surface (e.g., walls).
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Resets the ball to its initial position and velocity.
     */
    public void resetPosition() {
        x = BALL_START_X;
        y = BALL_START_Y;
        dx = BALL_DX;
        dy = BALL_DY;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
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
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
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
     * Gets the x velocity of the ball.
     *
     * @return the x velocity
     */
    public double getDx() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     *
     * @return the y velocity
     */
    public double getDy() {
        return dy;
    }
}