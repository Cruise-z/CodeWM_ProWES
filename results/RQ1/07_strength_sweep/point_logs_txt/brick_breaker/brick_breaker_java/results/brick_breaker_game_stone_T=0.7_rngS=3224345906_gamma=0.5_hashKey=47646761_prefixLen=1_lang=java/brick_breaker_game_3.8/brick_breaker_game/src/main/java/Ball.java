/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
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
     * Constructor for the Ball class.
     * Initializes the ball at the specified position with initial velocity.
     *
     * @param x the x-coordinate of the ball
     * @param y the y-coordinate of the ball
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     * Updates the ball's position on the screen.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball off surfaces.
     * Reverses the velocity in the specified direction.
     *
     * @param vertical true if bouncing vertically (y-direction), false if horizontally (x-direction)
     */
    public void bounce(boolean vertical) {
        if (vertical) {
            this.dy = -this.dy;
        } else {
            this.dx = -this.dx;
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
        
        // Calculate ball boundaries
        int ballLeft = this.x;
        int ballRight = this.x + SIZE;
        int ballTop = this.y;
        int ballBottom = this.y + SIZE;
        
        // Calculate other object boundaries
        int otherLeft = otherX;
        int otherRight = otherX + otherWidth;
        int otherTop = otherY;
        int otherBottom = otherY + otherHeight;
        
        // Check for intersection
        return ballRight > otherLeft && 
               ballLeft < otherRight && 
               ballBottom > otherTop && 
               ballTop < otherBottom;
    }
    
    /**
     * Gets the x-coordinate of the ball.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the ball.
     *
     * @return the y-coordinate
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