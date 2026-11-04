/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Radius of the ball */
    private int radius;
    
    /** Horizontal speed of the ball */
    private int dx;
    
    /** Vertical speed of the ball */
    private int dy;
    
    /** Default speed of the ball */
    private static final int BALL_SPEED = 3;

    /**
     * Constructor to initialize the ball with given position and radius.
     *
     * @param x      X coordinate of the ball
     * @param y      Y coordinate of the ball
     * @param radius Radius of the ball
     */
    public Ball(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = BALL_SPEED;
        this.dy = BALL_SPEED;
    }

    /**
     * Moves the ball by updating its position based on current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Makes the ball bounce off surfaces.
     * 
     * @param direction The direction of bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            dx = -dx;
        } else if ("vertical".equals(direction)) {
            dy = -dy;
        }
    }

    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        int closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        int distanceX = x - closestX;
        int distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared <= (radius * radius);
    }

    /**
     * Resets the ball to the center of the game area.
     * 
     * @param x X coordinate to reset to
     * @param y Y coordinate to reset to
     */
    public void resetPosition(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = BALL_SPEED;
        this.dy = BALL_SPEED;
    }

    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate of the ball
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate of the ball
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return Radius of the ball
     */
    public int getRadius() {
        return radius;
    }
}