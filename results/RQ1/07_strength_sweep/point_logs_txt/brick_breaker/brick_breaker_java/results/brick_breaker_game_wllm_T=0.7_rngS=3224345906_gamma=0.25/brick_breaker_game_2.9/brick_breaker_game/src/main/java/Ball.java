/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement and bouncing behavior.
 */
public class Ball {
    /** The x-coordinate of the ball's position. */
    private double x;
    
    /** The y-coordinate of the ball's position. */
    private double y;
    
    /** The velocity of the ball in the x-direction. */
    private double velocityX;
    
    /** The velocity of the ball in the y-direction. */
    private double velocityY;
    
    /** The radius of the ball. */
    private static final int RADIUS = 10;
    
    /** The speed at which the ball moves. */
    private static final int SPEED = 3;

    /**
     * Constructs a new Ball object with default position and velocity.
     */
    public Ball() {
        // Initialize ball at the center of the screen
        this.x = 400;
        this.y = 300;
        
        // Initialize velocity with random direction
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }

    /**
     * Moves the ball based on its current velocity.
     * Updates the ball's x and y coordinates.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Handles bouncing of the ball when it hits walls.
     * Reverses the velocity in the appropriate direction.
     */
    public void bounce() {
        // Bounce off left wall
        if (this.x - RADIUS <= 0) {
            this.velocityX = Math.abs(this.velocityX);
            this.x = RADIUS; // Prevents ball from getting stuck
        }
        
        // Bounce off right wall
        if (this.x + RADIUS >= 800) {
            this.velocityX = -Math.abs(this.velocityX);
            this.x = 800 - RADIUS; // Prevents ball from getting stuck
        }
        
        // Bounce off top wall
        if (this.y - RADIUS <= 0) {
            this.velocityY = Math.abs(this.velocityY);
            this.y = RADIUS; // Prevents ball from getting stuck
        }
        
        // Ball falls below the screen (game over condition)
        if (this.y + RADIUS >= 600) {
            // Reset ball to center
            this.x = 400;
            this.y = 300;
            this.velocityX = SPEED;
            this.velocityY = -SPEED;
        }
    }

    /**
     * Checks if the ball collides with a brick.
     * 
     * @param brick The brick to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean collidesWith(Brick brick) {
        if (brick == null) {
            return false;
        }
        
        // Calculate distance between ball and brick centers
        double dx = this.x - (brick.getX() + brick.getWidth() / 2);
        double dy = this.y - (brick.getY() + brick.getHeight() / 2);
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if distance is less than sum of radii
        return distance < (RADIUS + brick.getWidth() / 2);
    }

    /**
     * Gets the current x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the current y-coordinate of the ball.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius
     */
    public int getRadius() {
        return RADIUS;
    }
}