/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Speed of the ball */
    private static final double SPEED = 3.0;
    
    /** Velocity in x direction */
    private double velocityX;
    
    /** Velocity in y direction */
    private double velocityY;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with initial velocity.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Makes the ball bounce in the x direction.
     */
    public void bounceX() {
        this.velocityX = -this.velocityX;
    }
    
    /**
     * Makes the ball bounce in the y direction.
     */
    public void bounceY() {
        this.velocityY = -this.velocityY;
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
     * Gets the speed of the ball.
     *
     * @return the speed
     */
    public double getSpeed() {
        return SPEED;
    }
    
    /**
     * Gets the velocity in x direction.
     *
     * @return the velocity in x direction
     */
    public double getVelocityX() {
        return velocityX;
    }
    
    /**
     * Sets the velocity in x direction.
     *
     * @param velocityX the new velocity in x direction
     */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Gets the velocity in y direction.
     *
     * @return the velocity in y direction
     */
    public double getVelocityY() {
        return velocityY;
    }
    
    /**
     * Sets the velocity in y direction.
     *
     * @param velocityY the new velocity in y direction
     */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
}