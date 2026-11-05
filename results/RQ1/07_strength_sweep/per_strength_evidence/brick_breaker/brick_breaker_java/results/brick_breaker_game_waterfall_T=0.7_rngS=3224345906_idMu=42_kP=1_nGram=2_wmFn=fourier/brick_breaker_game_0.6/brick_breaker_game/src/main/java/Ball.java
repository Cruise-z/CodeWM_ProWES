/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private int x;
    
    /** The y-coordinate of the ball's position. */
    private int y;
    
    /** The x-direction velocity of the ball. */
    private int dx;
    
    /** The y-direction velocity of the ball. */
    private int dy;
    
    /** The radius of the ball. */
    private static final int RADIUS = 10;
    
    /** The default speed of the ball. */
    private static final int DEFAULT_SPEED = 3;

    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the initial x-coordinate of the ball
     * @param y the initial y-coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = DEFAULT_SPEED;
        this.dy = DEFAULT_SPEED;
    }

    /**
     * Moves the ball according to its velocity.
     * Updates the ball's x and y coordinates based on dx and dy.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Bounces the ball off a surface.
     * Reverses the velocity in the specified direction.
     *
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            this.dx = -this.dx;
        } else if ("y".equals(direction)) {
            this.dy = -this.dy;
        }
    }

    /**
     * Checks if the ball intersects with another object.
     * Uses a simple circle-rectangle intersection algorithm.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            // Calculate the closest point on the paddle to the ball
            int closestX = Math.max(paddle.getX(), Math.min(this.x, paddle.getX() + paddle.getWidth()));
            int closestY = Math.max(paddle.getY(), Math.min(this.y, paddle.getY() + paddle.getHeight()));
            
            // Calculate the distance between the ball's center and this closest point
            int distanceX = this.x - closestX;
            int distanceY = this.y - closestY;
            
            // If the distance is less than the radius, they're colliding
            return (distanceX * distanceX + distanceY * distanceY) < (RADIUS * RADIUS);
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Calculate the closest point on the brick to the ball
            int closestX = Math.max(brick.getX(), Math.min(this.x, brick.getX() + brick.getWidth()));
            int closestY = Math.max(brick.getY(), Math.min(this.y, brick.getY() + brick.getHeight()));
            
            // Calculate the distance between the ball's center and this closest point
            int distanceX = this.x - closestX;
            int distanceY = this.y - closestY;
            
            // If the distance is less than the radius, they're colliding
            return (distanceX * distanceX + distanceY * distanceY) < (RADIUS * RADIUS);
        }
        return false;
    }

    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public int getY() {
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
}