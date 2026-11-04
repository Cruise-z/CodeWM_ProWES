/**
 * Ball class represents the ball that bounces around the screen.
 * The ball moves and bounces off surfaces including the paddle and bricks.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The horizontal velocity of the ball. */
    private double dx;
    
    /** The vertical velocity of the ball. */
    private double dy;
    
    /** The speed of the ball. */
    private double speed;

    /**
     * Constructor to initialize the ball with default values.
     */
    public Ball() {
        this.x = 400; // Default x position
        this.y = 300; // Default y position
        this.radius = 10; // Default radius
        this.dx = 2; // Default horizontal velocity
        this.dy = -2; // Default vertical velocity
        this.speed = 2; // Default speed
    }

    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Bounces the ball off a surface by reversing its vertical velocity.
     */
    public void bounce() {
        this.dy = -this.dy;
    }

    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + this.radius > paddle.getX() && 
                    this.x - this.radius < paddle.getX() + paddle.getWidth() &&
                    this.y + this.radius > paddle.getY() && 
                    this.y - this.radius < paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            if (!brick.isActive()) {
                return false;
            }
            // Simple circle-rectangle intersection
            double closestX = Math.max(brick.getX(), Math.min(this.x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(this.y, brick.getY() + brick.getHeight()));
            
            double distanceX = this.x - closestX;
            double distanceY = this.y - closestY;
            
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared < (this.radius * this.radius);
        }
        return false;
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
    public double getRadius() {
        return this.radius;
    }

    /**
     * Gets the horizontal velocity of the ball.
     * 
     * @return the horizontal velocity
     */
    public double getDx() {
        return this.dx;
    }

    /**
     * Gets the vertical velocity of the ball.
     * 
     * @return the vertical velocity
     */
    public double getDy() {
        return this.dy;
    }
}