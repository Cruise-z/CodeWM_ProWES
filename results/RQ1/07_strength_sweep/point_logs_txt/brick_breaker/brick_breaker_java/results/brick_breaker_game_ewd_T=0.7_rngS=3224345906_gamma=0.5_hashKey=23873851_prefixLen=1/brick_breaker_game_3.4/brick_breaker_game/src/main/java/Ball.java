/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** Size of the ball (diameter). */
    private static final int SIZE = 20;
    
    /** Horizontal speed of the ball. */
    private int dx;
    
    /** Vertical speed of the ball. */
    private int dy;
    
    /** Minimum x position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum x position (right boundary). */
    private static final int MAX_X = 800 - SIZE; // Assuming window width is 800
    
    /** Minimum y position (top boundary). */
    private static final int MIN_Y = 0;
    
    /** Maximum y position (bottom boundary). */
    private static final int MAX_Y = 600 - SIZE; // Assuming window height is 600
    
    /**
     * Constructor for the Ball class.
     *
     * @param x initial x position of the ball
     * @param y initial y position of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        // Initialize ball with a random direction
        this.dx = 3;
        this.dy = -3;
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface.
     *
     * @param axis the axis to bounce on ("x" or "y")
     */
    public void bounce(String axis) {
        if ("x".equals(axis)) {
            dx = -dx;
        } else if ("y".equals(axis)) {
            dy = -dy;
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
        
        int otherX = other.getX();
        int otherY = other.getY();
        int otherWidth = other.getWidth();
        int otherHeight = other.getHeight();
        
        // Check if the ball's center is within the object's bounds
        int ballCenterX = x + SIZE / 2;
        int ballCenterY = y + SIZE / 2;
        
        // Check horizontal overlap
        boolean horizontalOverlap = (ballCenterX > otherX) && (ballCenterX < otherX + otherWidth);
        
        // Check vertical overlap
        boolean verticalOverlap = (ballCenterY > otherY) && (ballCenterY < otherY + otherHeight);
        
        return horizontalOverlap && verticalOverlap;
    }
    
    /**
     * Gets the current x position of the ball.
     *
     * @return x position of the ball
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the ball.
     *
     * @return y position of the ball
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     *
     * @return size of the ball
     */
    public int getSize() {
        return SIZE;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return horizontal velocity of the ball
     */
    public int getDx() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return vertical velocity of the ball
     */
    public int getDy() {
        return dy;
    }
}