/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement and bouncing behavior.
 */
public class Ball {
    /** Default radius of the ball. */
    private static final int DEFAULT_RADIUS = 10;
    
    /** Default x position of the ball. */
    private static final int DEFAULT_X = 400;
    
    /** Default y position of the ball. */
    private static final int DEFAULT_Y = 300;
    
    /** Default x velocity of the ball. */
    private static final int DEFAULT_VELOCITY_X = 5;
    
    /** Default y velocity of the ball. */
    private static final int DEFAULT_VELOCITY_Y = -5;
    
    /** Radius of the ball. */
    private int radius;
    
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** X velocity of the ball. */
    private int velocityX;
    
    /** Y velocity of the ball. */
    private int velocityY;

    /**
     * Constructs a new Ball with default properties.
     */
    public Ball() {
        this.radius = DEFAULT_RADIUS;
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.velocityX = DEFAULT_VELOCITY_X;
        this.velocityY = DEFAULT_VELOCITY_Y;
    }

    /**
     * Moves the ball based on its current velocity.
     * This method updates the ball's position for the next frame.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Handles bouncing behavior when the ball hits walls or objects.
     * This method reverses the appropriate velocity component(s) to simulate a bounce.
     */
    public void bounce() {
        // In a full implementation, this would check for collisions
        // and reverse velocities accordingly
        // For now, we just simulate the method signature as per the design
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Gets the x coordinate of the ball's position.
     *
     * @return the x coordinate of the ball's position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the ball's position.
     *
     * @return the y coordinate of the ball's position
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the x velocity of the ball.
     *
     * @return the x velocity of the ball
     */
    public int getVelocityX() {
        return velocityX;
    }

    /**
     * Gets the y velocity of the ball.
     *
     * @return the y velocity of the ball
     */
    public int getVelocityY() {
        return velocityY;
    }
}