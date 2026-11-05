/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement and bouncing physics.
 */
public class Ball {
    /** The x-coordinate of the ball */
    private int x;
    
    /** The y-coordinate of the ball */
    private int y;
    
    /** The velocity in x direction */
    private int velocityX;
    
    /** The velocity in y direction */
    private int velocityY;
    
    /** The radius of the ball */
    private int radius;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default properties.
     */
    public Ball() {
        this.x = 0;
        this.y = 0;
        this.velocityX = 2;
        this.velocityY = -2;
        this.radius = 10;
    }

    /**
     * Moves the ball to a new position based on its velocity.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     */
    public void bounce() {
        this.velocityX = -this.velocityX;
        this.velocityY = -this.velocityY;
    }

    /**
     * Gets the x-coordinate of the ball.
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball.
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the radius of the ball.
     * @return the radius
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Gets the velocity in x direction.
     * @return the velocityX
     */
    public int getVelocityX() {
        return velocityX;
    }

    /**
     * Gets the velocity in y direction.
     * @return the velocityY
     */
    public int getVelocityY() {
        return velocityY;
    }
}