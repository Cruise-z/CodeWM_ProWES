/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball's center. */
    private int x;
    
    /** Y coordinate of the ball's center. */
    private int y;
    
    /** X velocity of the ball. */
    private int dx;
    
    /** Y velocity of the ball. */
    private int dy;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Initial speed of the ball. */
    private static final int INITIAL_BALL_SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with initial speed.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     * @param speed initial speed of the ball
     */
    public Ball(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.dx = speed;
        this.dy = speed;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off a horizontal surface (e.g., ceiling or floor).
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Bounces the ball off a vertical surface (e.g., walls).
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Checks if the ball intersects with another object (paddle or brick).
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        // Calculate the distance between the centers of the ball and the other object
        int otherCenterX = other.getX() + other.getWidth() / 2;
        int otherCenterY = other.getY() + other.getHeight() / 2;
        int ballCenterX = this.x;
        int ballCenterY = this.y;
        
        int dx = Math.abs(ballCenterX - otherCenterX);
        int dy = Math.abs(ballCenterY - otherCenterY);
        
        // Calculate the sum of half-widths and half-heights
        int sumOfHalfWidths = BALL_RADIUS + other.getWidth() / 2;
        int sumOfHalfHeights = BALL_RADIUS + other.getHeight() / 2;
        
        // Check if the ball intersects with the other object
        return dx < sumOfHalfWidths && dy < sumOfHalfHeights;
    }
    
    /**
     * Resets the ball to the center of the screen.
     *
     * @param x new X coordinate
     * @param y new Y coordinate
     */
    public void reset(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = INITIAL_BALL_SPEED;
        this.dy = INITIAL_BALL_SPEED;
    }
    
    /**
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the radius of the ball.
     *
     * @return ball radius
     */
    public int getRadius() {
        return BALL_RADIUS;
    }
}