/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and intersection checking.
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
     * @param x      X coordinate of the ball's center
     * @param y      Y coordinate of the ball's center
     * @param speedX Horizontal speed of the ball
     * @param speedY Vertical speed of the ball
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
     * Makes the ball bounce off a vertical surface (e.g., wall).
     */
    public void bounceVertical() {
        this.speedY = -this.speedY;
    }

    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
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
     * Gets the X coordinate of the ball's center.
     *
     * @return X coordinate of the ball's center
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the Y coordinate of the ball's center.
     *
     * @return Y coordinate of the ball's center
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the size of the ball.
     *
     * @return Size of the ball
     */
    public int getSize() {
        return this.size;
    }

    /**
     * Sets the horizontal speed of the ball.
     *
     * @param speedX New horizontal speed
     */
    public void setSpeedX(int speedX) {
        this.speedX = speedX;
    }
}