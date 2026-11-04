/**
 * Ball class represents the ball that bounces around the screen in the Brick Breaker game.
 * The ball moves and bounces off walls, the paddle, and bricks.
 */
public class Ball {
    
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private final double radius;
    
    /** Horizontal speed of the ball. */
    private double dx;
    
    /** Vertical speed of the ball. */
    private double dy;
    
    /** Initial speed of the ball. */
    private static final double BALL_SPEED = 3.0;
    
    /** Angle of the ball's movement in radians. */
    private double angle;
    
    /**
     * Constructs a new Ball with the specified position and radius.
     *
     * @param x      the x coordinate of the ball's center
     * @param y      the y coordinate of the ball's center
     * @param radius the radius of the ball
     * @param speed  the initial speed of the ball
     */
    public Ball(double x, double y, double radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = speed;
        this.dy = -speed; // Start moving upward
        this.angle = 0.0;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off a horizontal surface (like a wall or paddle).
     */
    public void bounceHorizontal() {
        this.dx = -this.dx;
    }
    
    /**
     * Makes the ball bounce off a vertical surface (like a wall).
     */
    public void bounceVertical() {
        this.dy = -this.dy;
    }
    
    /**
     * Sets the angle of the ball's movement.
     *
     * @param angle the new angle in radians
     */
    public void setAngle(double angle) {
        this.angle = angle;
        // Recalculate dx and dy based on angle and speed
        double speed = Math.sqrt(dx * dx + dy * dy);
        this.dx = speed * Math.cos(angle);
        this.dy = speed * Math.sin(angle);
    }
    
    /**
     * Checks if the ball intersects with another object (like a paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Simple circle-rectangle intersection test
        double closestX = Math.max(other.getX(), Math.min(this.x, other.getX() + other.getWidth()));
        double closestY = Math.max(other.getY(), Math.min(this.y, other.getY() + other.getHeight()));
        
        double distanceX = this.x - closestX;
        double distanceY = this.y - closestY;
        
        double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
        
        return distanceSquared < (this.radius * this.radius);
    }
    
    /**
     * Resets the ball's position to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Assuming window width is 800
        this.y = 300; // Assuming window height is 600
        this.dx = BALL_SPEED;
        this.dy = -BALL_SPEED;
    }
    
    /**
     * Gets the x coordinate of the ball's center.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball's center.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public double getRadius() {
        return radius;
    }
}