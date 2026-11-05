/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Size of the ball. */
    private static final int SIZE = 10;
    
    /** Horizontal direction of the ball (-1 for left, 1 for right). */
    private double directionX;
    
    /** Vertical direction of the ball (-1 for up, 1 for down). */
    private double directionY;
    
    /** Speed of the ball movement. */
    private static final double SPEED = 3.0;

    /**
     * Constructor for the Ball class.
     *
     * @param x initial X coordinate of the ball
     * @param y initial Y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        // Initialize with random direction
        this.directionX = Math.random() > 0.5 ? 1.0 : -1.0;
        this.directionY = -1.0; // Start moving upward
    }

    /**
     * Moves the ball based on its current direction and speed.
     */
    public void move() {
        this.x += directionX * SPEED;
        this.y += directionY * SPEED;
    }

    /**
     * Bounces the ball off a surface.
     *
     * @param horizontal true if bouncing off a horizontal surface (walls), false if vertical (ceiling/floor)
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            // Horizontal bounce (side walls)
            directionX = -directionX;
        } else {
            // Vertical bounce (top wall or paddle)
            directionY = -directionY;
        }
    }

    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + SIZE > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + SIZE > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + SIZE > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + SIZE > brick.getY();
        }
        return false;
    }

    /**
     * Gets the X coordinate of the ball.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the ball.
     *
     * @return the Y coordinate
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
     * Gets the horizontal direction of the ball.
     *
     * @return the horizontal direction
     */
    public double getDirectionX() {
        return directionX;
    }

    /**
     * Gets the vertical direction of the ball.
     *
     * @return the vertical direction
     */
    public double getDirectionY() {
        return directionY;
    }

    /**
     * Sets the horizontal direction of the ball.
     *
     * @param directionX the new horizontal direction
     */
    public void setDirectionX(double directionX) {
        this.directionX = directionX;
    }

    /**
     * Sets the vertical direction of the ball.
     *
     * @param directionY the new vertical direction
     */
    public void setDirectionY(double directionY) {
        this.directionY = directionY;
    }
}