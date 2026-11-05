/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private int x;
    
    /** Y coordinate of the ball's center. */
    private int y;
    
    /** Size of the ball (diameter). */
    private int size;
    
    /** Horizontal speed of the ball. */
    private int speedX;
    
    /** Vertical speed of the ball. */
    private int speedY;

    /**
     * Constructs a new Ball with the specified position and speed.
     *
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param speedX the horizontal speed of the ball
     * @param speedY the vertical speed of the ball
     */
    public Ball(int x, int y, int speedX, int speedY) {
        this.x = x;
        this.y = y;
        this.size = 10;
        this.speedX = speedX;
        this.speedY = speedY;
    }

    /**
     * Moves the ball according to its current speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Makes the ball bounce off a horizontal surface (e.g., ceiling or floor).
     */
    public void bounceHorizontal() {
        this.speedX = -this.speedX;
    }

    /**
     * Makes the ball bounce off a vertical surface (e.g., walls).
     */
    public void bounceVertical() {
        this.speedY = -this.speedY;
    }

    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the closest point on the rectangle to the ball's center
        int closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        int closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        // Calculate the distance between the ball's center and this closest point
        int distanceX = this.x - closestX;
        int distanceY = this.y - closestY;
        
        // If the distance is less than the ball's radius, they intersect
        int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        int radiusSquared = (this.size / 2) * (this.size / 2);
        
        return distanceSquared < radiusSquared;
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
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return size;
    }

    /**
     * Sets the horizontal speed of the ball.
     *
     * @param speedX the new horizontal speed
     */
    public void setSpeedX(int speedX) {
        this.speedX = speedX;
    }

    /**
     * Gets the horizontal speed of the ball.
     *
     * @return the horizontal speed
     */
    public int getSpeedX() {
        return speedX;
    }

    /**
     * Gets the vertical speed of the ball.
     *
     * @return the vertical speed
     */
    public int getSpeedY() {
        return speedY;
    }
}