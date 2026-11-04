/**
 * Ball class represents the ball in the Brick Breaker game.
 * The ball moves around the game area and bounces off walls and bricks.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The radius of the ball. */
    private double radius;
    
    /** The speed of the ball in the x direction. */
    private double speedX;
    
    /** The speed of the ball in the y direction. */
    private double speedY;

    /**
     * Constructs a new Ball with default properties.
     * Initializes the ball at the center of the screen with standard size and speed.
     */
    public Ball() {
        // Default ball properties
        this.x = 400.0;  // Centered horizontally
        this.y = 300.0;  // Centered vertically
        this.radius = 10.0;
        this.speedX = 3.0;
        this.speedY = -3.0;
    }

    /**
     * Moves the ball based on its current speed.
     * This method updates the ball's position in the game loop.
     */
    public void move() {
        // Update ball position
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Handles bouncing of the ball off walls.
     * Reverses the ball's vertical speed when it hits the top or bottom wall.
     * Reverses the ball's horizontal speed when it hits the left or right wall.
     */
    public void bounce() {
        // Bounce off left and right walls
        if (this.x - this.radius <= 0 || this.x + this.radius >= 800) {
            this.speedX = -this.speedX;
        }
        
        // Bounce off top wall
        if (this.y - this.radius <= 0) {
            this.speedY = -this.speedY;
        }
        
        // Ball goes below the paddle (game over condition)
        if (this.y + this.radius >= 600) {
            // Reset ball position for simplicity
            this.x = 400.0;
            this.y = 300.0;
            this.speedX = 3.0;
            this.speedY = -3.0;
        }
    }

    // Getters and setters for ball properties
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Sets the x-coordinate of the ball.
     *
     * @param x the new x-coordinate
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Sets the y-coordinate of the ball.
     *
     * @param y the new y-coordinate
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Sets the radius of the ball.
     *
     * @param radius the new radius
     */
    public void setRadius(double radius) {
        this.radius = radius;
    }

    /**
     * Gets the speed of the ball in the x direction.
     *
     * @return the speedX
     */
    public double getSpeedX() {
        return speedX;
    }

    /**
     * Sets the speed of the ball in the x direction.
     *
     * @param speedX the new speedX
     */
    public void setSpeedX(double speedX) {
        this.speedX = speedX;
    }

    /**
     * Gets the speed of the ball in the y direction.
     *
     * @return the speedY
     */
    public double getSpeedY() {
        return speedY;
    }

    /**
     * Sets the speed of the ball in the y direction.
     *
     * @param speedY the new speedY
     */
    public void setSpeedY(double speedY) {
        this.speedY = speedY;
    }
}