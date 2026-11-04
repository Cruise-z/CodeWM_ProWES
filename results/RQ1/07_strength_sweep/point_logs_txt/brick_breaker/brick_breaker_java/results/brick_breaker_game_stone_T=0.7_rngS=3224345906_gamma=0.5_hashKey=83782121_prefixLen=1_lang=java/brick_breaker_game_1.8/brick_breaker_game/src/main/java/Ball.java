/**
 * Ball class represents the ball in the Brick Breaker game.
 * The ball moves around the screen and bounces off walls, paddle, and bricks.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 10;
    
    /** Speed of the ball. */
    private static final int SPEED = 3;
    
    /** Current horizontal direction of the ball (-1 for left, 1 for right). */
    private int directionX;
    
    /** Current vertical direction of the ball (-1 for up, 1 for down). */
    private int directionY;
    
    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the x coordinate of the ball's center
     * @param y the y coordinate of the ball's center
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.directionX = 1;  // Start moving to the right
        this.directionY = -1; // Start moving upward
    }
    
    /**
     * Updates the ball's position based on its current direction and speed.
     */
    public void move() {
        this.x += SPEED * directionX;
        this.y += SPEED * directionY;
    }
    
    /**
     * Changes the ball's horizontal direction.
     */
    public void bounceX() {
        this.directionX *= -1;
    }
    
    /**
     * Changes the ball's vertical direction.
     */
    public void bounceY() {
        this.directionY *= -1;
    }
    
    /**
     * Sets the horizontal direction of the ball.
     * 
     * @param direction the new horizontal direction (-1 for left, 1 for right)
     */
    public void setDirection(double direction) {
        // Normalize the direction to be either -1 or 1
        if (direction < 0) {
            this.directionX = -1;
        } else if (direction > 0) {
            this.directionX = 1;
        } else {
            this.directionX = 0;
        }
    }
    
    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection check
        double closestX = Math.max(other.getX(), Math.min(x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(y, other.getY() + other.getHeight()));
        
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (SIZE / 2) * (SIZE / 2);
    }
    
    /**
     * Gets the x coordinate of the ball's center.
     *
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball's center.
     *
     * @return the y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
}