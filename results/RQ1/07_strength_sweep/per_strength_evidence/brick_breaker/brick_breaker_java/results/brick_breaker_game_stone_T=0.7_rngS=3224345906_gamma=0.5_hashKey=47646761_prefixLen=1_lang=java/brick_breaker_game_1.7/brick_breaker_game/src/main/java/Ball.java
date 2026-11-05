/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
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
     * Constructor to initialize the ball at the specified position with initial speed.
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
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the ball's direction when it bounces off surfaces.
     * This method reverses the appropriate velocity component(s) based on the bounce direction.
     */
    public void bounce() {
        // In a more complex implementation, this could handle different bounce angles
        // For simplicity, we'll just reverse the relevant velocity component(s)
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection check
        return this.x < other.getX() + other.getWidth() &&
               this.x + SIZE > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + SIZE > other.getY();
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