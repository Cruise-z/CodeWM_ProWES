/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement and bouncing mechanics.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The horizontal velocity of the ball. */
    private double dx;
    
    /** The vertical velocity of the ball. */
    private double dy;
    
    /** The speed of the ball. */
    private double speed;

    /**
     * Default constructor for the Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = 400.0;  // Default x position
        this.y = 300.0;  // Default y position
        this.radius = 10.0;  // Default radius
        this.dx = 2.0;  // Default horizontal velocity
        this.dy = -2.0;  // Default vertical velocity
        this.speed = 2.0;  // Default speed
    }

    /**
     * Moves the ball by updating its position based on velocity.
     * This method updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    /**
     * Handles bouncing mechanics when the ball hits surfaces.
     * This method reverses the vertical velocity to simulate bouncing.
     */
    public void bounce() {
        // Simple bounce logic - reverse vertical direction
        this.dy = -this.dy;
    }

    // Getters and setters for ball properties
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getDx() {
        return dx;
    }

    public void setDx(double dx) {
        this.dx = dx;
    }

    public double getDy() {
        return dy;
    }

    public void setDy(double dy) {
        this.dy = dy;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}