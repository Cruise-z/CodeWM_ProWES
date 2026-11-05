/**
 * Ball class represents the ball in the Brick Breaker game.
 * This class handles the ball's position, movement, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private double x;
    
    /** Y coordinate of the ball */
    private double y;
    
    /** Size of the ball */
    private int size;
    
    /** Horizontal velocity of the ball */
    private double dx;
    
    /** Vertical velocity of the ball */
    private double dy;
    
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
    public Ball(double x, double y, double dx, double dy) {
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
    public Ball(double x, double y) {
        this(x, y, DEFAULT_DX, DEFAULT_DY);
    }
    
    /**
     * Moves the ball according to its velocity.
     */
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }
    
    /**
     * Bounces the ball horizontally (reverses horizontal velocity).
     */
    public void bounceX() {
        this.dx = -this.dx;
    }
    
    /**
     * Bounces the ball vertically (reverses vertical velocity).
     */
    public void bounceY() {
        this.dy = -this.dy;
    }
    
    /**
     * Gets the X coordinate of the ball.
     * 
     * @return X coordinate of the ball
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the Y coordinate of the ball.
     * 
     * @return Y coordinate of the ball
     */
    public double getY() {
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
    public double getDX() {
        return this.dx;
    }
    
    /**
     * Gets the vertical velocity of the ball.
     * 
     * @return Vertical velocity of the ball
     */
    public double getDY() {
        return this.dy;
    }
    
    /**
     * Sets the horizontal velocity of the ball.
     * 
     * @param dx New horizontal velocity
     */
    public void setDX(double dx) {
        this.dx = dx;
    }
    
    /**
     * Sets the vertical velocity of the ball.
     * 
     * @param dy New vertical velocity
     */
    public void setDY(double dy) {
        this.dy = dy;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Brick other) {
        return this.x < other.getX() + other.getWidth() &&
               this.x + this.size > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + this.size > other.getY();
    }
    
    /**
     * Checks if the ball intersects with another object.
     * 
     * @param other The object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Paddle other) {
        return this.x < other.getX() + other.getWidth() &&
               this.x + this.size > other.getX() &&
               this.y < other.getY() + other.getHeight() &&
               this.y + this.size > other.getY();
    }
}