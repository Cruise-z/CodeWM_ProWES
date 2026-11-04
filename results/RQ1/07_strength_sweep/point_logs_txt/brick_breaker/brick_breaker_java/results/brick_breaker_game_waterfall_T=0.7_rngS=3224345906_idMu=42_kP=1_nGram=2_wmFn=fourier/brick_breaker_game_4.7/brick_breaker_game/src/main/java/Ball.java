/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** X velocity of the ball. */
    private int dx;
    
    /** Y velocity of the ball. */
    private int dy;
    
    /** Diameter of the ball. */
    private static final int BALL_DIAMETER = 20;
    
    /** Default speed of the ball. */
    private static final int BALL_SPEED = 5;
    
    /**
     * Constructor initializes the ball at the specified position with default velocity.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = BALL_SPEED;
        this.dy = -BALL_SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method should be called every frame to update the ball's position.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * 
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            dx = -dx;
        } else if ("y".equals(direction)) {
            dy = -dy;
        }
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
     * 
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x < paddle.getX() + paddle.getWidth() &&
                   x + BALL_DIAMETER > paddle.getX() &&
                   y < paddle.getY() + paddle.getHeight() &&
                   y + BALL_DIAMETER > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return x < brick.getX() + brick.getWidth() &&
                   x + BALL_DIAMETER > brick.getX() &&
                   y < brick.getY() + brick.getHeight() &&
                   y + BALL_DIAMETER > brick.getY();
        }
        return false;
    }
    
    /**
     * Resets the ball to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400;
        this.y = 300;
        this.dx = BALL_SPEED;
        this.dy = -BALL_SPEED;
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
     * Gets the diameter of the ball.
     *
     * @return ball diameter
     */
    public int getDiameter() {
        return BALL_DIAMETER;
    }
}