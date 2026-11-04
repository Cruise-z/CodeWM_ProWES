/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, bouncing, and collision detection.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** X velocity of the ball */
    private double velocityX;
    
    /** Y velocity of the ball */
    private double velocityY;
    
    /** Speed of the ball */
    private final double speed;
    
    /**
     * Constructor to initialize the ball at the specified position with initial speed.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     * @param speed the initial speed of the ball
     */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Initialize with a random direction (angle in radians)
        double angle = Math.random() * Math.PI / 2 + Math.PI / 4; // Between 45 and 135 degrees
        this.velocityX = speed * Math.cos(angle);
        this.velocityY = -speed * Math.sin(angle); // Negative because we want it to go up initially
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method updates the ball's position in the game loop.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the Y velocity.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Bounces the ball off a surface by reversing the X velocity.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Sets the direction of the ball based on an angle in radians.
     *
     * @param angle the angle in radians
     */
    public void setDirection(double angle) {
        this.velocityX = speed * Math.cos(angle);
        this.velocityY = -speed * Math.sin(angle);
    }
    
    /**
     * Checks if the ball collides with another object.
     *
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle collision detection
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
     * Gets the width of the ball (same as size since it's a square).
     *
     * @return the width
     */
    public int getWidth() {
        return SIZE;
    }
    
    /**
     * Gets the height of the ball (same as size since it's a square).
     *
     * @return the height
     */
    public int getHeight() {
        return SIZE;
    }
}