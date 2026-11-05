/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Velocity in x direction */
    private double velocityX;
    
    /** Velocity in y direction */
    private double velocityY;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Speed of the ball */
    private double speed;
    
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
        this.velocityX = speed;
        this.velocityY = -speed; // Start moving upwards
    }
    
    /**
     * Move the ball based on its current velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Bounce the ball off surfaces by reversing velocity components.
     */
    public void bounce() {
        this.velocityX = -this.velocityX;
        this.velocityY = -this.velocityY;
    }
    
    /**
     * Check if the ball collides with another object.
     *
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x < brick.getX() + brick.getWidth() &&
                    this.x + SIZE > brick.getX() &&
                    this.y < brick.getY() + brick.getHeight() &&
                    this.y + SIZE > brick.getY());
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x < paddle.getX() + paddle.getWidth() &&
                    this.x + SIZE > paddle.getX() &&
                    this.y < paddle.getY() + paddle.getHeight() &&
                    this.y + SIZE > paddle.getY());
        }
        return false;
    }
    
    /**
     * Reset the ball position to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Center of 800px wide screen
        this.y = 300; // Center of 600px high screen
        this.velocityX = this.speed;
        this.velocityY = -this.speed;
    }
    
    /**
     * Get the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
    
    /**
     * Get the velocity in x direction.
     *
     * @return the velocity in x direction
     */
    public double getVelocityX() {
        return velocityX;
    }
    
    /**
     * Get the velocity in y direction.
     *
     * @return the velocity in y direction
     */
    public double getVelocityY() {
        return velocityY;
    }
    
    /**
     * Set the velocity in x direction.
     *
     * @param velocityX the new velocity in x direction
     */
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Set the velocity in y direction.
     *
     * @param velocityY the new velocity in y direction
     */
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
    
    /**
     * Get the speed of the ball.
     *
     * @return the speed
     */
    public double getSpeed() {
        return speed;
    }
}