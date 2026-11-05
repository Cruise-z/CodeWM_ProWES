/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The x-component of the ball's velocity. */
    private double velocityX;
    
    /** The y-component of the ball's velocity. */
    private double velocityY;
    
    /** The radius of the ball. */
    private static final int RADIUS = 10;
    
    /** The default x-coordinate of the ball's position. */
    private static final double DEFAULT_X = 400.0;
    
    /** The default y-coordinate of the ball's position. */
    private static final double DEFAULT_Y = 300.0;
    
    /** The default x-component of the ball's velocity. */
    private static final double DEFAULT_VELOCITY_X = 2.0;
    
    /** The default y-component of the ball's velocity. */
    private static final double DEFAULT_VELOCITY_Y = -2.0;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball at the default position with default velocity.
     */
    public Ball() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.velocityX = DEFAULT_VELOCITY_X;
        this.velocityY = DEFAULT_VELOCITY_Y;
    }

    /**
     * Sets the position of the ball.
     *
     * @param x the x-coordinate of the ball's position
     * @param y the y-coordinate of the ball's position
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the ball's position.
     *
     * @return the x-coordinate of the ball's position
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the ball's position.
     *
     * @return the y-coordinate of the ball's position
     */
    public double getY() {
        return y;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param velocityX the x-component of the ball's velocity
     * @param velocityY the y-component of the ball's velocity
     */
    public void setVelocity(double velocityX, double velocityY) {
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    /**
     * Gets the x-component of the ball's velocity.
     *
     * @return the x-component of the ball's velocity
     */
    public double getVelocityX() {
        return velocityX;
    }

    /**
     * Gets the y-component of the ball's velocity.
     *
     * @return the y-component of the ball's velocity
     */
    public double getVelocityY() {
        return velocityY;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return RADIUS;
    }

    /**
     * Moves the ball by updating its position based on its velocity.
     * This method is called every frame to update the ball's position.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }

    /**
     * Bounces the ball horizontally (reverses x velocity).
     */
    public void bounceX() {
        velocityX = -velocityX;
    }

    /**
     * Bounces the ball vertically (reverses y velocity).
     */
    public void bounceY() {
        velocityY = -velocityY;
    }

    /**
     * Checks if the ball collides with another object (paddle or brick).
     * Collision detection is done using distance comparison between centers.
     *
     * @param other the object to check collision with
     * @return true if the ball collides with the other object, false otherwise
     */
    public boolean collidesWith(GameObject other) {
        // Calculate the distance between the centers of the ball and the other object
        double centerX = x;
        double centerY = y;
        double otherCenterX = other.getX() + other.getWidth() / 2.0;
        double otherCenterY = other.getY() + other.getHeight() / 2.0;
        
        double dx = centerX - otherCenterX;
        double dy = centerY - otherCenterY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Collision occurs if the distance is less than or equal to the sum of radii
        return distance <= (RADIUS + Math.max(other.getWidth(), other.getHeight()) / 2.0);
    }
}