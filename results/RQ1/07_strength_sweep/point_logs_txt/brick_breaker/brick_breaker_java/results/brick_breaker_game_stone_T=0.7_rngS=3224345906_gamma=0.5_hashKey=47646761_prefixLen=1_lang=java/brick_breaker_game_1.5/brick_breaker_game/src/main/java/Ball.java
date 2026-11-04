/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Diameter of the ball */
    private static final int SIZE = 20;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /** Speed of the ball */
    private final double speed;
    
    /**
     * Constructor to initialize the ball at the specified position with given speed.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Updates the ball position based on its velocity.
     */
    public void move() {
        this.x += dx;
        this.y += dy;
    }
    
    /**
     * Changes the direction of the ball when it bounces.
     * This method reverses the vertical component of the velocity.
     */
    public void bounce() {
        this.dy = -dy;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the distance between centers
        double centerX = x + SIZE / 2.0;
        double centerY = y + SIZE / 2.0;
        double otherCenterX = other.getX() + other.getWidth() / 2.0;
        double otherCenterY = other.getY() + other.getHeight() / 2.0;
        
        // Calculate the distance between centers
        double dx = centerX - otherCenterX;
        double dy = centerY - otherCenterY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Calculate the sum of radii
        double radiusSum = SIZE / 2.0 + Math.max(other.getWidth(), other.getHeight()) / 2.0;
        
        return distance < radiusSum;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public double getDx() {
        return dx;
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
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public double getDy() {
        return dy;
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