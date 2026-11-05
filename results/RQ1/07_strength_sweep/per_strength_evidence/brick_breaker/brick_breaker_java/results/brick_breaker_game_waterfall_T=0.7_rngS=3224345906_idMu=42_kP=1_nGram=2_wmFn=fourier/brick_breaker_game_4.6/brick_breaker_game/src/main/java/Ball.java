/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** X velocity of the ball. */
    private int dx;
    
    /** Y velocity of the ball. */
    private int dy;
    
    /** Radius of the ball. */
    private static final int BALL_RADIUS = 10;
    
    /** Default speed of the ball. */
    private static final int BALL_SPEED = 5;
    
    /**
     * Constructor initializes the ball at the specified position.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = BALL_SPEED;
        this.dy = -BALL_SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball in the specified direction.
     *
     * @param direction the direction to bounce ("x" or "y")
     */
    public void bounce(String direction) {
        if ("x".equals(direction)) {
            this.dx = -this.dx;
        } else if ("y".equals(direction)) {
            this.dy = -this.dy;
        }
    }
    
    /**
     * Checks if the ball intersects with another object.
     *
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Calculate the distance between the centers of the ball and the other object
        int centerX = this.x;
        int centerY = this.y;
        int otherCenterX = other.getX() + other.getWidth() / 2;
        int otherCenterY = other.getY() + other.getHeight() / 2;
        
        // Calculate the distance between the centers
        int distX = Math.abs(centerX - otherCenterX);
        int distY = Math.abs(centerY - otherCenterY);
        
        // Calculate the sum of half-widths and half-heights
        int sumHalfWidths = BALL_RADIUS + other.getWidth() / 2;
        int sumHalfHeights = BALL_RADIUS + other.getHeight() / 2;
        
        // Check if the distance is less than the sum of half-widths and half-heights
        return distX < sumHalfWidths && distY < sumHalfHeights;
    }
    
    /**
     * Resets the ball to the center of the screen.
     */
    public void resetPosition() {
        this.x = 400; // Center of the screen
        this.y = 300; // Center of the screen
        this.dx = BALL_SPEED;
        this.dy = -BALL_SPEED;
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