/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** X velocity of the ball */
    private double dx;
    
    /** Y velocity of the ball */
    private double dy;
    
    /** Radius of the ball */
    private static final int BALL_RADIUS = 10;
    
    /** Constructor to initialize the ball at a given position with initial speed */
    public Ball(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        // Initialize ball with random direction but moving upwards
        this.dx = speed * (Math.random() > 0.5 ? 1 : -1);
        this.dy = -speed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     * This method should be called to update the ball's position.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * 
     * @param direction the direction to bounce ("horizontal" or "vertical")
     */
    public void bounce(String direction) {
        if ("horizontal".equals(direction)) {
            dx = -dx;
        } else if ("vertical".equals(direction)) {
            dy = -dy;
        }
    }
    
    /**
     * Checks if the ball collides with another object (paddle or brick).
     * 
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            return x + BALL_RADIUS >= paddle.getX() && 
                   x - BALL_RADIUS <= paddle.getX() + paddle.getWidth() &&
                   y + BALL_RADIUS >= paddle.getY() && 
                   y - BALL_RADIUS <= paddle.getY() + paddle.getHeight();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            // Simple rectangle collision detection
            return x + BALL_RADIUS >= brick.getX() && 
                   x - BALL_RADIUS <= brick.getX() + brick.getWidth() &&
                   y + BALL_RADIUS >= brick.getY() && 
                   y - BALL_RADIUS <= brick.getY() + brick.getHeight();
        }
        return false;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate of the ball
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate of the ball
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return radius of the ball
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}