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
    private double size;
    
    /** Horizontal velocity of the ball */
    private double directionX;
    
    /** Vertical velocity of the ball */
    private double directionY;
    
    /** Constructor to initialize the ball */
    public Ball(double x, double y, double size, double initialSpeed) {
        this.x = x;
        this.y = y;
        this.size = size;
        // Set initial direction: moving upwards and to the right
        this.directionX = initialSpeed;
        this.directionY = -initialSpeed;
    }
    
    /** Move the ball based on its current direction and speed */
    public void move() {
        this.x += this.directionX;
        this.y += this.directionY;
    }
    
    /** Bounce the ball off surfaces by reversing appropriate directions */
    public void bounce() {
        // This method is currently a placeholder
        // In a full implementation, this would handle bouncing logic
    }
    
    /** Check if the ball intersects with another object */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return this.x < paddle.getX() + paddle.getWidth() &&
                   this.x + this.size > paddle.getX() &&
                   this.y < paddle.getY() + paddle.getHeight() &&
                   this.y + this.size > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x < brick.getX() + brick.getWidth() &&
                   this.x + this.size > brick.getX() &&
                   this.y < brick.getY() + brick.getHeight() &&
                   this.y + this.size > brick.getY();
        }
        return false;
    }
    
    /** Get the X coordinate of the ball */
    public double getX() {
        return this.x;
    }
    
    /** Get the Y coordinate of the ball */
    public double getY() {
        return this.y;
    }
    
    /** Get the size of the ball */
    public double getSize() {
        return this.size;
    }
    
    /** Set the X coordinate of the ball */
    public void setX(double x) {
        this.x = x;
    }
    
    /** Set the Y coordinate of the ball */
    public void setY(double y) {
        this.y = y;
    }
    
    /** Get the horizontal velocity of the ball */
    public double getDirectionX() {
        return this.directionX;
    }
    
    /** Get the vertical velocity of the ball */
    public double getDirectionY() {
        return this.directionY;
    }
    
    /** Set the horizontal velocity of the ball */
    public void setDirectionX(double directionX) {
        this.directionX = directionX;
    }
    
    /** Set the vertical velocity of the ball */
    public void setDirectionY(double directionY) {
        this.directionY = directionY;
    }
}