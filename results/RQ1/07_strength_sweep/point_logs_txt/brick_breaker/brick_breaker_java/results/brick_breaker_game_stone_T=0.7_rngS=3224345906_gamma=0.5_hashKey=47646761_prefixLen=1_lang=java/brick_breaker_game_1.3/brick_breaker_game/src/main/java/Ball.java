/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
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
    
    /** Constructor to initialize the ball at the specified position with initial velocity */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = -speed;
    }
    
    /**
     * Updates the ball position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the ball's direction when it bounces off surfaces.
     * @param newDx the new horizontal velocity
     * @param newDy the new vertical velocity
     */
    public void bounce(double newDx, double newDy) {
        this.dx = newDx;
        this.dy = newDy;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     * @param dx the new horizontal velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     * @param dy the new vertical velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Gets the x coordinate of the ball.
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     * @return the horizontal velocity
     */
    public double getDX() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     * @return the vertical velocity
     */
    public double getDY() {
        return dy;
    }
    
    /**
     * Checks if the ball intersects with a given brick.
     * @param brick the brick to check intersection with
     * @return true if the ball intersects the brick, false otherwise
     */
    public boolean intersects(Brick brick) {
        return this.x < brick.getX() + brick.getWidth() &&
               this.x + SIZE > brick.getX() &&
               this.y < brick.getY() + brick.getHeight() &&
               this.y + SIZE > brick.getY();
    }
}