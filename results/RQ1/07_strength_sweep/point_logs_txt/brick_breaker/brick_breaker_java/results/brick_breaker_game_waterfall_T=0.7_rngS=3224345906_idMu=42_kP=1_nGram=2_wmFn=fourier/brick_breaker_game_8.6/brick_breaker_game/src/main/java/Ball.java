/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private int radius;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Speed of the ball. */
    private double speed;

    /**
     * Constructs a new Ball at the specified position with given radius and speed.
     *
     * @param x the x coordinate of the ball's center
     * @param y the y coordinate of the ball's center
     * @param radius the radius of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speed = speed;
        this.dx = speed;
        this.dy = -speed;
    }

    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Changes the horizontal direction of the ball's velocity.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }

    /**
     * Changes the vertical direction of the ball's velocity.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }

    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the distance between the centers of the ball and the other object
        double centerX = other.getX() + other.getWidth() / 2.0;
        double centerY = other.getY() + other.getHeight() / 2.0;
        
        // Calculate the distance between the ball's center and the other object's center
        double distX = Math.abs(this.x - centerX);
        double distY = Math.abs(this.y - centerY);
        
        // Calculate the maximum distance allowed for intersection
        double maxX = other.getWidth() / 2.0 + this.radius;
        double maxY = other.getHeight() / 2.0 + this.radius;
        
        // Check if the distance is less than the maximum allowed distance
        return distX < maxX && distY < maxY;
    }

    /**
     * Gets the x coordinate of the ball's center.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the ball's center.
     *
     * @return the y coordinate
     */
    public double getY() {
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
     * Sets the x coordinate of the ball's center.
     *
     * @param x the new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Sets the y coordinate of the ball's center.
     *
     * @param y the new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx the new horizontal velocity
     */
    public void setDx(double dx) {
        this.dx = dx;
    }

    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy the new vertical velocity
     */
    public void setDy(double dy) {
        this.dy = dy;
    }
}