/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement, bouncing, and collision detection of the ball.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Default speed of the ball */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Constructor for the Ball class.
     * 
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = -DEFAULT_SPEED;
    }

    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Handles bouncing of the ball when it collides with surfaces.
     * Reverses the appropriate velocity component.
     */
    public void bounce() {
        dy = -dy;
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
        
        // Simple rectangle intersection check
        return x < other.getX() + other.getWidth() &&
               x + SIZE > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + SIZE > other.getY();
    }
    
    /**
     * Resets the ball to its initial position and velocity.
     */
    public void reset() {
        x = 400; // Assuming window width is 800
        y = 300; // Assuming window height is 600
        dx = DEFAULT_SPEED;
        dy = -DEFAULT_SPEED;
    }
    
    /**
     * Gets the X coordinate of the ball.
     * 
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     * 
     * @return the Y coordinate
     */
    public double getY() {
        return y;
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
     * Gets the vertical velocity of the ball.
     * 
     * @return the vertical velocity
     */
    public double getDy() {
        return dy;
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
    
    /**
     * Gets the size of the ball.
     * 
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
}