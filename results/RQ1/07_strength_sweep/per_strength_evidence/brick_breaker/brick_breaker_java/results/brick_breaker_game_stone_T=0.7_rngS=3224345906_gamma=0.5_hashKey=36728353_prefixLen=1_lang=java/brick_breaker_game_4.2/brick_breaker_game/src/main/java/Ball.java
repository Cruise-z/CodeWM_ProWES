/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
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
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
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
     * Constructor to initialize the ball with default dimensions and velocity.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Ball(int x, int y) {
        this(x, y, 3, -3); // Default velocity
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Reverses the horizontal direction of the ball.
     */
    public void reverseXDirection() {
        this.dx = -this.dx;
    }
    
    /**
     * Reverses the vertical direction of the ball.
     */
    public void reverseYDirection() {
        this.dy = -this.dy;
    }
    
    /**
     * Checks if the ball intersects with another object (like paddle or brick).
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
     * Gets the X coordinate of the ball.
     *
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Sets the X coordinate of the ball.
     *
     * @param x new X coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     *
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the Y coordinate of the ball.
     *
     * @param y new Y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Gets the width of the ball.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Sets the width of the ball.
     *
     * @param width new width
     */
    public void setWidth(int width) {
        this.width = width;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Sets the height of the ball.
     *
     * @param height new height
     */
    public void setHeight(int height) {
        this.height = height;
    }
    
    /**
     * Gets the horizontal velocity of the ball.
     *
     * @return horizontal velocity
     */
    public int getDx() {
        return dx;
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
     * Gets the vertical velocity of the ball.
     *
     * @return vertical velocity
     */
    public int getDy() {
        return dy;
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