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
    private static final int DEFAULT_DX = 3;
    
    /** Default vertical speed of the ball */
    private static final int DEFAULT_DY = 3;
    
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
     * Moves the ball.
     * This method updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off a surface in the X direction.
     * Reverses the horizontal velocity.
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Makes the ball bounce off a surface in the Y direction.
     * Reverses the vertical velocity.
     */
    public void bounceY() {
        this.dy = -this.dy;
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
        
        // Calculate the boundaries of the ball
        int ballLeft = this.x;
        int ballRight = this.x + this.size;
        int ballTop = this.y;
        int ballBottom = this.y + this.size;
        
        // Calculate the boundaries of the other object
        int otherLeft = other.getX();
        int otherRight = other.getX() + other.getWidth();
        int otherTop = other.getY();
        int otherBottom = other.getY() + other.getHeight();
        
        // Check if the rectangles intersect
        return ballRight > otherLeft && 
               ballLeft < otherRight && 
               ballBottom > otherTop && 
               ballTop < otherBottom;
    }
    
    /**
     * Gets the X coordinate of the ball.
     * 
     * @return X coordinate of the ball
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     * 
     * @return Y coordinate of the ball
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the size of the ball.
     * 
     * @return Size of the ball
     */
    public int getSize() {
        return this.size;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     * 
     * @return Horizontal velocity of the ball
     */
    public int getDx() {
        return this.dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     * 
     * @return Vertical velocity of the ball
     */
    public int getDy() {
        return this.dy;
    }
}