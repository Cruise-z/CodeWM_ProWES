/**
 * Ball class represents the ball in the Brick Breaker game.
 * The ball moves around the screen and bounces off walls, paddle, and bricks.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 10;
    
    /** Speed of the ball. */
    private static final double SPEED = 3.0;
    
    /** Horizontal velocity of the ball. */
    private double dx;
    
    /** Vertical velocity of the ball. */
    private double dy;
    
    /** Default x velocity. */
    private static final double DEFAULT_DX = SPEED;
    
    /** Default y velocity. */
    private static final double DEFAULT_DY = -SPEED;
    
    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the x coordinate of the ball's center
     * @param y the y coordinate of the ball's center
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_DX;
        this.dy = DEFAULT_DY;
    }
    
    /**
     * Updates the ball's position based on its velocity.
     * In a real game, this would be called every frame.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Changes the ball's horizontal velocity direction.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Changes the ball's vertical velocity direction.
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Sets the ball's direction based on a value between -0.5 and 0.5.
     * This affects the horizontal velocity component.
     *
     * @param direction the direction value to set
     */
    public void setDirection(double direction) {
        // Normalize direction to be between -0.5 and 0.5
        direction = Math.max(-0.5, Math.min(0.5, direction));
        // Scale the direction to affect dx
        this.dx = direction * SPEED * 2;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * This is a simple circle-rectangle intersection test.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Check if ball is within paddle's vertical bounds
            if (this.y + SIZE/2 >= paddle.getY() && this.y - SIZE/2 <= paddle.getY() + paddle.getHeight()) {
                // Check if ball is within paddle's horizontal bounds
                if (this.x + SIZE/2 >= paddle.getX() && this.x - SIZE/2 <= paddle.getX() + paddle.getWidth()) {
                    return true;
                }
            }
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Calculate the closest point on the brick to the ball
            double closestX = Math.max(brick.getX(), Math.min(this.x, brick.getX() + brick.getWidth()));
            double closestY = Math.max(brick.getY(), Math.min(this.y, brick.getY() + brick.getHeight()));
            
            // Calculate distance between ball center and closest point
            double distanceX = this.x - closestX;
            double distanceY = this.y - closestY;
            
            // Check if the distance is less than or equal to the ball radius
            double distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
            return distanceSquared <= (SIZE/2) * (SIZE/2);
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }
}