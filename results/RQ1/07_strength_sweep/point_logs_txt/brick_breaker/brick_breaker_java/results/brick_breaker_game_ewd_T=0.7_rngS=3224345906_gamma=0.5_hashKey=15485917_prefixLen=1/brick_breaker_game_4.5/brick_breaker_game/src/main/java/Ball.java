/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement of the ball and collision detection.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private int x;
    
    /** The y-coordinate of the ball's position. */
    private int y;
    
    /** The radius of the ball. */
    private int radius;
    
    /** The horizontal speed of the ball. */
    private int speedX;
    
    /** The vertical speed of the ball. */
    private int speedY;
    
    /** The width of the game area. */
    private static final int GAME_WIDTH = 800;
    
    /** The height of the game area. */
    private static final int GAME_HEIGHT = 600;

    /**
     * Constructor initializes the ball with default properties.
     */
    public Ball() {
        this.x = 400;      // Default x position (centered horizontally)
        this.y = 300;      // Default y position (centered vertically)
        this.radius = 10;  // Default radius
        this.speedX = 3;   // Default horizontal speed
        this.speedY = 3;   // Default vertical speed
    }

    /**
     * Moves the ball according to its current speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Makes the ball bounce off surfaces by reversing its speed.
     */
    public void bounce() {
        this.speedX = -this.speedX;
        this.speedY = -this.speedY;
    }

    /**
     * Checks if the ball collides with another object.
     *
     * @param other the object to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Object other) {
        if (other instanceof Brick) {
            Brick brick = (Brick) other;
            if (brick.isDestroyed()) {
                return false;
            }
            
            // Simple circle-rectangle collision detection
            int closestX = Math.max(brick.getX(), Math.min(this.x, brick.getX() + brick.getWidth()));
            int closestY = Math.max(brick.getY(), Math.min(this.y, brick.getY() + brick.getHeight()));
            
            int distanceX = this.x - closestX;
            int distanceY = this.y - closestY;
            
            double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY);
            
            return distance < this.radius;
        } else if (other instanceof Paddle) {
            Paddle paddle = (Paddle) other;
            
            // Simple circle-rectangle collision detection
            int closestX = Math.max(paddle.getX(), Math.min(this.x, paddle.getX() + paddle.getWidth()));
            int closestY = Math.max(paddle.getY(), Math.min(this.y, paddle.getY() + paddle.getHeight()));
            
            int distanceX = this.x - closestX;
            int distanceY = this.y - closestY;
            
            double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY);
            
            return distance < this.radius;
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
        return this.radius;
    }
}