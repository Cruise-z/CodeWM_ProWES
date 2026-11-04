/**
 * Ball class represents the ball that bounces around the screen.
 * This class handles the ball's movement and bouncing logic.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Diameter of the ball. */
    private static final int DIAMETER = 20;
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Radius of the ball. */
    private static final int RADIUS = DIAMETER / 2;

    /**
     * Constructor for the Ball class.
     *
     * @param x initial x coordinate of the ball
     * @param y initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = 3.0; // Default horizontal speed
        this.dy = -3.0; // Default vertical speed
    }

    /**
     * Moves the ball according to its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Makes the ball bounce off surfaces.
     * This changes the vertical direction of the ball's velocity.
     */
    public void bounce() {
        dy = -dy;
    }

    /**
     * Checks if the ball intersects with another object.
     * This is a simple circle-rectangle intersection check.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Get the bounding box of the other object
        double otherLeft = other.getX();
        double otherRight = other.getX() + other.getWidth();
        double otherTop = other.getY();
        double otherBottom = other.getY() + other.getHeight();
        
        // Find the closest point on the rectangle to the circle
        double closestX = Math.max(otherLeft, Math.min(x, otherRight));
        double closestY = Math.max(otherTop, Math.min(y, otherBottom));
        
        // Calculate the distance between the circle's center and this closest point
        double distanceX = x - closestX;
        double distanceY = y - closestY;
        
        // If the distance is less than the radius, they intersect
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        return distanceSquared < (RADIUS * RADIUS);
    }

    /**
     * Resets the ball to the center of the screen.
     */
    public void reset() {
        x = 400; // Center of the screen
        y = 300; // Center of the screen
        dx = 3.0; // Reset horizontal speed
        dy = -3.0; // Reset vertical speed
    }

    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the horizontal speed of the ball.
     *
     * @return horizontal speed
     */
    public double getDX() {
        return dx;
    }

    /**
     * Gets the vertical speed of the ball.
     *
     * @return vertical speed
     */
    public double getDY() {
        return dy;
    }

    /**
     * Sets the horizontal speed of the ball.
     *
     * @param dx new horizontal speed
     */
    public void setDX(double dx) {
        this.dx = dx;
    }

    /**
     * Sets the vertical speed of the ball.
     *
     * @param dy new vertical speed
     */
    public void setDY(double dy) {
        this.dy = dy;
    }

    /**
     * Gets the diameter of the ball.
     *
     * @return diameter
     */
    public int getDiameter() {
        return DIAMETER;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return radius
     */
    public int getRadius() {
        return RADIUS;
    }
}