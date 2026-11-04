/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private int radius;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Speed of the ball. */
    private double speed;
    
    /** Constructor initializes the ball at the specified position with given radius and speed. */
    public Ball(double x, double y, int radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speed = speed;
        // Initialize ball moving diagonally (up and to the right)
        this.dx = speed;
        this.dy = -speed;
    }
    
    /** Updates the ball's position based on its velocity. */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /** Makes the ball bounce off surfaces. */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            // Bounce off vertical surfaces (walls)
            this.dx = -this.dx;
        } else {
            // Bounce off horizontal surfaces (ceiling, paddle, bricks)
            this.dy = -this.dy;
        }
    }
    
    /** Checks if the ball intersects with another object. */
    public boolean intersects(Paddle paddle) {
        // Simple rectangle intersection check
        return (this.x + this.radius > paddle.getX() - paddle.getWidth() / 2 &&
                this.x - this.radius < paddle.getX() + paddle.getWidth() / 2 &&
                this.y + this.radius > paddle.getY() - paddle.getHeight() / 2 &&
                this.y - this.radius < paddle.getY() + paddle.getHeight() / 2);
    }
    
    /** Checks if the ball intersects with a brick. */
    public boolean intersects(Brick brick) {
        // Simple rectangle intersection check
        return (this.x + this.radius > brick.getX() &&
                this.x - this.radius < brick.getX() + brick.getWidth() &&
                this.y + this.radius > brick.getY() &&
                this.y - this.radius < brick.getY() + brick.getHeight());
    }
    
    /** Gets the x coordinate of the ball. */
    public double getX() {
        return x;
    }
    
    /** Gets the y coordinate of the ball. */
    public double getY() {
        return y;
    }
    
    /** Gets the radius of the ball. */
    public int getRadius() {
        return radius;
    }
}