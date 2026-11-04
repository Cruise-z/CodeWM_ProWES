/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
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
    
    /** Speed of the ball movement */
    private static final int SPEED = 3;

    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = SPEED;
    }

    /**
     * Moves the ball according to its velocity.
     * This method should be called in the game loop to update ball position.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Bounces the ball off surfaces.
     * 
     * @param horizontal true if bouncing off a vertical surface (wall), false if bouncing off a horizontal surface (ceiling/paddle)
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            this.dx = -this.dx;
        } else {
            this.dy = -this.dy;
        }
    }

    /**
     * Checks if the ball intersects with another object (paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        int closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        int distanceX = this.x - closestX;
        int distanceY = this.y - closestY;
        
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (RADIUS * RADIUS);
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