/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** Radius of the ball. */
    private static final int RADIUS = 10;
    
    /** Horizontal speed of the ball. */
    private int dx;
    
    /** Vertical speed of the ball. */
    private int dy;
    
    /** Width of the game window. */
    private static final int WINDOW_WIDTH = 800;
    
    /** Height of the game window. */
    private static final int WINDOW_HEIGHT = 600;

    /**
     * Constructor for the Ball class.
     *
     * @param x initial x position of the ball
     * @param y initial y position of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        // Initialize ball with a random direction
        this.dx = 3;
        this.dy = -3;
    }

    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Bounces the ball off a surface.
     *
     * @param axis the axis to bounce on ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            dx = -dx;
        } else if ("y".equals(axis)) {
            dy = -dy;
        }
    }

    /**
     * Checks if the ball intersects with another object.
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
        return distanceSquared <= (RADIUS * RADIUS);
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
        return RADIUS;
    }
}