/**
 * Ball class that represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing physics.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private double x;
    
    /** Y coordinate of the ball's center. */
    private double y;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Speed of the ball in the x direction. */
    private double speedX;
    
    /** Speed of the ball in the y direction. */
    private double speedY;
    
    /** Default speed of the ball. */
    private static final double DEFAULT_SPEED = 3.0;

    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the x coordinate of the ball's center
     * @param y the y coordinate of the ball's center
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.speedX = DEFAULT_SPEED;
        this.speedY = -DEFAULT_SPEED;
    }

    /**
     * Moves the ball according to its current speed.
     */
    public void move() {
        this.x += this.speedX;
        this.y += this.speedY;
    }

    /**
     * Bounces the ball off a horizontal surface (like a wall or the top of the screen).
     */
    public void bounceX() {
        this.speedX = -this.speedX;
    }

    /**
     * Bounces the ball off a vertical surface (like a wall or the side of the screen).
     */
    public void bounceY() {
        this.speedY = -this.speedY;
    }

    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the distance between the centers of the ball and the other object
        double dx = this.x - other.getX();
        double dy = this.y - other.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if the distance is less than the sum of the radii
        return distance < (BALL_RADIUS + other.getWidth() / 2);
    }

    /**
     * Resets the ball to its initial position.
     */
    public void resetPosition() {
        this.x = 400; // Center of the game area
        this.y = 300; // Center of the game area
        this.speedX = DEFAULT_SPEED;
        this.speedY = -DEFAULT_SPEED;
    }

    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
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
        return BALL_RADIUS;
    }
}