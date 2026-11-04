/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Width of the ball */
    private int width;
    
    /** Height of the ball */
    private int height;
    
    /** Horizontal velocity of the ball */
    private int dx;
    
    /** Vertical velocity of the ball */
    private int dy;
    
    /** Default width of the ball */
    private static final int DEFAULT_WIDTH = 10;
    
    /** Default height of the ball */
    private static final int DEFAULT_HEIGHT = 10;
    
    /**
     * Constructor to initialize the ball with given position and velocity.
     *
     * @param x      initial x coordinate
     * @param y      initial y coordinate
     * @param dx     horizontal velocity
     * @param dy     vertical velocity
     */
    public Ball(int x, int y, int dx, int dy) {
        this.x = x;
        this.y = y;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.dx = dx;
        this.dy = dy;
    }
    
    /**
     * Constructor to initialize the ball with default size and velocity.
     *
     * @param x  initial x coordinate
     * @param y  initial y coordinate
     */
    public Ball(int x, int y) {
        this(x, y, 3, -3);
    }
    
    /**
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Makes the ball bounce off surfaces by reversing its velocity.
     */
    public void bounce() {
        this.dy = -this.dy;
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
        
        return this.x < other.getX() + other.getWidth() &&
               this.x + this.width > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + this.height > other.getY();
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the ball.
     *
     * @return width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return height
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return horizontal velocity
     */
    public int getDx() {
        return this.dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     *
     * @return vertical velocity
     */
    public int getDy() {
        return this.dy;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     *
     * @param dx new horizontal velocity
     */
    public void setDx(int dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     *
     * @param dy new vertical velocity
     */
    public void setDy(int dy) {
        this.dy = dy;
    }
}