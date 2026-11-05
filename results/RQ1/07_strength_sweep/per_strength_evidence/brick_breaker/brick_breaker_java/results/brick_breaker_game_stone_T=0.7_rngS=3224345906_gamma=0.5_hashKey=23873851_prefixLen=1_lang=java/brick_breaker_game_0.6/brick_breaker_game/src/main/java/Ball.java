/**
 * Ball class represents the ball that bounces around the screen.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private int x;
    
    /** The y-coordinate of the ball's position. */
    private int y;
    
    /** The diameter of the ball. */
    private int diameter;
    
    /** The horizontal speed of the ball. */
    private int speedX;
    
    /** The vertical speed of the ball. */
    private int speedY;

    /**
     * Constructor to initialize the ball with default values.
     */
    public Ball() {
        this.x = 400;      // Default x position
        this.y = 300;      // Default y position
        this.diameter = 20; // Default diameter
        this.speedX = 3;   // Default horizontal speed
        this.speedY = 3;   // Default vertical speed
    }

    /**
     * Moves the ball by updating its position based on its speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Makes the ball bounce by reversing its vertical speed.
     */
    public void bounce() {
        this.speedY = -this.speedY;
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
            return this.x < paddle.getX() + paddle.getWidth() &&
                   this.x + this.diameter > paddle.getX() &&
                   this.y < paddle.getY() + paddle.getHeight() &&
                   this.y + this.diameter > paddle.getY();
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return this.x < brick.getX() + brick.getWidth() &&
                   this.x + this.diameter > brick.getX() &&
                   this.y < brick.getY() + brick.getHeight() &&
                   this.y + this.diameter > brick.getY();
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
     * Gets the diameter of the ball.
     *
     * @return the diameter
     */
    public int getDiameter() {
        return this.diameter;
    }
}