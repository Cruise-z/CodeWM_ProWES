/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Radius of the ball */
    private int radius;
    
    /** Horizontal speed of the ball */
    private int dx;
    
    /** Vertical speed of the ball */
    private int dy;
    
    /** Default speed of the ball */
    private static final int DEFAULT_SPEED = 3;

    /**
     * Constructor to initialize the ball.
     *
     * @param x      X coordinate of the ball
     * @param y      Y coordinate of the ball
     * @param radius Radius of the ball
     */
    public Ball(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.dx = DEFAULT_SPEED;
        this.dy = DEFAULT_SPEED;
    }

    /**
     * Moves the ball by updating its position based on current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Makes the ball bounce off surfaces.
     * 
     * @param direction The direction to bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            this.dx = -this.dx;
        } else if ("vertical".equals(direction)) {
            this.dy = -this.dy;
        }
    }

    /**
     * Resets the ball to the specified position.
     * 
     * @param x X coordinate to reset to
     * @param y Y coordinate to reset to
     */
    public void reset(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = DEFAULT_SPEED;
    }

    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return (this.x + this.radius >= paddle.getX() &&
                    this.x - this.radius <= paddle.getX() + paddle.getWidth() &&
                    this.y + this.radius >= paddle.getY() &&
                    this.y - this.radius <= paddle.getY() + paddle.getHeight());
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return (this.x + this.radius >= brick.getX() &&
                    this.x - this.radius <= brick.getX() + brick.getWidth() &&
                    this.y + this.radius >= brick.getY() &&
                    this.y - this.radius <= brick.getY() + brick.getHeight());
        }
        return false;
    }

    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return Radius
     */
    public int getRadius() {
        return radius;
    }
}