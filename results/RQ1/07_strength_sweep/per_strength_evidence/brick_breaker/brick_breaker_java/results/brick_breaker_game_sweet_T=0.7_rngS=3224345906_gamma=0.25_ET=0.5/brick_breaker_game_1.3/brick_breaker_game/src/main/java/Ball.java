/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball */
    private double x;
    
    /** The y-coordinate of the ball */
    private double y;
    
    /** The radius of the ball */
    private static final int RADIUS = 10;
    
    /** The speed of the ball in the x direction */
    private double speedX;
    
    /** The speed of the ball in the y direction */
    private double speedY;
    
    /** The default speed of the ball */
    private static final double DEFAULT_SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at the specified position.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.speedX = DEFAULT_SPEED;
        this.speedY = -DEFAULT_SPEED;
    }
    
    /**
     * Updates the ball's position based on its speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }
    
    /**
     * Makes the ball bounce off a surface in the x direction.
     */
    public void bounceX() {
        this.speedX = -this.speedX;
    }
    
    /**
     * Makes the ball bounce off a surface in the y direction.
     */
    public void bounceY() {
        this.speedY = -this.speedY;
    }
    
    /**
     * Resets the ball to the center of the screen.
     */
    public void reset() {
        this.x = 400; // Center of 800px wide screen
        this.y = 300; // Center of 600px high screen
        this.speedX = DEFAULT_SPEED;
        this.speedY = -DEFAULT_SPEED;
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return RADIUS;
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if there is an intersection, false otherwise
     */
    public boolean intersects(Brick other) {
        // Simple circle-rectangle intersection detection
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (RADIUS * RADIUS);
    }
    
    /**
     * Checks if the ball intersects with the paddle.
     *
     * @param paddle the paddle to check intersection with
     * @return true if there is an intersection, false otherwise
     */
    public boolean intersects(Paddle paddle) {
        return paddle.intersects(this);
    }
}