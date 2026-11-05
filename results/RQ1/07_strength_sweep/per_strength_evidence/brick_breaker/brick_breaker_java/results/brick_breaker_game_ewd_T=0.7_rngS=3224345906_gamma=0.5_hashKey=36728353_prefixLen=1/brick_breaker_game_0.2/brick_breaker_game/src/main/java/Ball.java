/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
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
    
    /** Default x position */
    private static final int DEFAULT_X = 400;
    
    /** Default y position */
    private static final int DEFAULT_Y = 300;
    
    /** Default width */
    private static final int DEFAULT_WIDTH = 10;
    
    /** Default height */
    private static final int DEFAULT_HEIGHT = 10;
    
    /** Default horizontal speed */
    private static final int DEFAULT_DX = 2;
    
    /** Default vertical speed */
    private static final int DEFAULT_DY = -2;
    
    /**
     * Constructor for Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.dx = DEFAULT_DX;
        this.dy = DEFAULT_DY;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Bounces the ball off a surface.
     * @param horizontal true if bouncing horizontally, false if vertically
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            dx = -dx;
        } else {
            dy = -dy;
        }
    }
    
    /**
     * Resets the ball to its initial position.
     */
    public void resetPosition() {
        x = DEFAULT_X;
        y = DEFAULT_Y;
        dx = DEFAULT_DX;
        dy = DEFAULT_DY;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * @param other the object to check intersection with
     * @return true if intersecting, false otherwise
     */
    public boolean intersects(GameObject other) {
        return x < other.getX() + other.getWidth() &&
               x + width > other.getX() &&
               y < other.getY() + other.getHeight() &&
               y + height > other.getY();
    }
    
    /**
     * Gets the x coordinate of the ball.
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the ball.
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the ball.
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}