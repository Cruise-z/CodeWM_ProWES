/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Constructor to initialize the ball at a specific position with initial velocity.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param initialSpeed initial speed of the ball
     */
    public Ball(double x, double y, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.dx = initialSpeed;
        this.dy = -initialSpeed; // Start moving upwards
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Changes the direction of the ball when it bounces off surfaces.
     */
    public void bounce() {
        dy = -dy;
    }
    
    /**
     * Checks if the ball intersects with another object (brick or paddle).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the object, false otherwise
     */
    public boolean intersects(GameObject other) {
        return x < other.getX() + other.getWidth() &&
               x + SIZE > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + SIZE > other.getY();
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
     * Gets the size of the ball.
     * 
     * @return size
     */
    public int getSize() {
        return SIZE;
    }
    
    /**
     * Gets the x velocity of the ball.
     * 
     * @return x velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the y velocity of the ball.
     * 
     * @return y velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Sets the x velocity of the ball.
     * 
     * @param dx new x velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the y velocity of the ball.
     * 
     * @param dy new y velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Sets the x coordinate of the ball.
     * 
     * @param x new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the ball.
     * 
     * @param y new y coordinate
     */
    public void setY(double y) {
        this.y = y;
    }
}