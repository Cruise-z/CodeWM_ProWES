/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Velocity in x direction */
    private double velocityX;
    
    /** Velocity in y direction */
    private double velocityY;
    
    /** Width of the ball */
    private static final int WIDTH = 10;
    
    /** Height of the ball */
    private static final int HEIGHT = 10;
    
    /** Default speed of the ball */
    private static final double SPEED = 3.0;

    /**
     * Constructs a new Ball at the specified position with initial velocity.
     *
     * @param x the x coordinate of the ball
     * @param y the y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = -SPEED;
    }

    /**
     * Updates the ball's position based on its velocity.
     * This method should be called regularly to animate the ball.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    /**
     * Changes the ball's horizontal velocity direction.
     */
    public void bounceHorizontal() {
        this.velocityX = -this.velocityX;
    }

    /**
     * Changes the ball's vertical velocity direction.
     */
    public void bounceVertical() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Makes the ball bounce off surfaces (used for walls and paddle).
     * This method reverses the vertical velocity to simulate bouncing.
     */
    public void bounce() {
        this.velocityY = -this.velocityY;
    }

    /**
     * Checks if the ball intersects with another object (brick or paddle).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        return this.x < other.getX() + other.getWidth() &&
               this.x + this.WIDTH > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + this.HEIGHT > other.getY();
    }

    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the ball.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the ball.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}