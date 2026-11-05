/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Size of the ball */
    private int size;
    
    /** Horizontal velocity of the ball */
    private int dx;
    
    /** Vertical velocity of the ball */
    private int dy;
    
    /** Default size of the ball */
    private static final int DEFAULT_SIZE = 10;
    
    /** Default horizontal speed of the ball */
    private static final int DEFAULT_DX = 5;
    
    /** Default vertical speed of the ball */
    private static final int DEFAULT_DY = 5;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x      X coordinate of the ball
     * @param y      Y coordinate of the ball
     * @param dx     Horizontal velocity of the ball
     * @param dy     Vertical velocity of the ball
     */
    public Ball(int x, int y, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.size = DEFAULT_SIZE;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Constructor for the Ball class with default values.
     * 
     * @param x X coordinate of the ball
     * @param y Y coordinate of the ball
     */
    public Ball(int x, int y) {
        this(x, y, DEFAULT_DX, DEFAULT_DY);
    }
    
    /**
     * Moves the ball by updating its position based on velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball horizontally (reverses x velocity).
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Bounces the ball vertically (reverses y velocity).
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false;
        }
        
        // Simple rectangle intersection check
        return x < other.getX() + other.getWidth() &&
               x + size > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + size > other.getY();
    }
    
    /**
     * Gets the X coordinate of the ball.
     * 
     * @return X coordinate of the ball
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     * 
     * @return Y coordinate of the ball
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the size of the ball.
     * 
     * @return Size of the ball
     */
    public int getSize() {
        return size;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     * 
     * @return Horizontal velocity of the ball
     */
    public int getDx() {
        return dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     * 
     * @return Vertical velocity of the ball
     */
    public int getDy() {
        return dy;
    }
}