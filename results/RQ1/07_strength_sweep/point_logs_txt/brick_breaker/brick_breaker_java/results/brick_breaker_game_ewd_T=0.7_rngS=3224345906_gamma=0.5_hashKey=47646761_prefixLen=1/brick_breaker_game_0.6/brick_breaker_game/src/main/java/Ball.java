/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Size of the ball */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private int dx;
    
    /** Vertical velocity of the ball */
    private int dy;
    
    /** Speed of the ball movement */
    private static final int SPEED = 3;

    /**
     * Constructor to initialize the ball at the specified position.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = SPEED;
    }

    /**
     * Moves the ball based on its current position and velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }

    /**
     * Bounces the ball either horizontally or vertically.
     *
     * @param horizontal true if bounce is horizontal, false if vertical
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            dx = -dx;
        } else {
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
        
        // Check if ball's center is within the object boundaries
        int ballCenterX = x + SIZE / 2;
        int ballCenterY = y + SIZE / 2;
        
        return ballCenterX > otherX && 
               ballCenterX < otherX + otherWidth && 
               ballCenterY > otherY && 
               ballCenterY < otherY + otherHeight;
    }

    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the size of the ball.
     *
     * @return the size
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return the horizontal velocity
     */
    public int getDx() {
        return dx;
    }

    /**
     * Gets the vertical velocity of the ball.
     *
     * @return the vertical velocity
     */
    public int getDy() {
        return dy;
    }
}