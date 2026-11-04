/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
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
    
    /** Speed at which the ball moves */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball according to its current velocity.
     * This method should be called every frame to update the ball's position.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     * 
     * @param horizontal whether to reverse horizontal velocity
     * @param vertical whether to reverse vertical velocity
     */
    public void bounce(boolean horizontal, boolean vertical) {
        if (horizontal) {
            dx = -dx;
        }
        if (vertical) {
            dy = -dy;
        }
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
        dx = SPEED;
        dy = -SPEED;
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
}