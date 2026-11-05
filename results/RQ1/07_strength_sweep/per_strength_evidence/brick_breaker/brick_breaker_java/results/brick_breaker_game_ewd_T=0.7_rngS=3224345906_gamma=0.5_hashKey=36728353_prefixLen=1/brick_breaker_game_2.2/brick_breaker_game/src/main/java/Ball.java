/**
 * Ball class represents the ball that bounces around the screen.
 * The ball moves according to its velocity and can bounce off walls, paddle, and bricks.
 */
public class Ball {
    
    /** Radius of the ball. */
    private final int radius;
    
    /** X coordinate of the ball's center. */
    private int x;
    
    /** Y coordinate of the ball's center. */
    private int y;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /**
     * Constructs a new Ball with the specified properties.
     *
     * @param radius radius of the ball
     * @param x initial x position of the ball
     * @param y initial y position of the ball
     * @param dx initial x velocity of the ball
     * @param dy initial y velocity of the ball
     */
    public Ball(int radius, int x, int y, double dx, double dy) {
        this.radius = radius;
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Reverses the ball's x velocity (bounce off vertical walls).
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Reverses the ball's y velocity (bounce off horizontal surfaces).
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * This is a simple circle-rectangle intersection test.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Get the bounding rectangle of the other object
        int otherLeft = other.getX();
        int otherRight = other.getX() + other.getWidth();
        int otherTop = other.getY();
        int otherBottom = other.getY() + other.getHeight();
        
        // Find the closest point to the circle within the rectangle
        int closestX = Math.max(otherLeft, Math.min(this.x, otherRight));
        int closestY = Math.max(otherTop, Math.min(this.y, otherBottom));
        
        // Calculate the distance between the circle's center and this closest point
        int distanceX = this.x - closestX;
        int distanceY = this.y - closestY;
        
        // If the distance is less than the circle's radius, an intersection occurs
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (this.radius * this.radius);
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius of the ball
     */
    public int getRadius() {
        return this.radius;
    }
    
    /**
     * Gets the x velocity of the ball.
     *
     * @return x velocity of the ball
     */
    public double getDx() {
        return this.dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     *
     * @return y velocity of the ball
     */
    public double getDy() {
        return this.dy;
    }
}