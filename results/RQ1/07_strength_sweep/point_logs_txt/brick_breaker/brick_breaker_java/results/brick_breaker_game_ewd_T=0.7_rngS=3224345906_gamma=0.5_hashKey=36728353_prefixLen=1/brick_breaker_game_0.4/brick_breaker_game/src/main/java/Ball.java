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
    
    /** Velocity in x direction */
    private int velocityX;
    
    /** Velocity in y direction */
    private int velocityY;
    
    /** Default x position */
    private static final int DEFAULT_X = 400;
    
    /** Default y position */
    private static final int DEFAULT_Y = 300;
    
    /** Default width */
    private static final int DEFAULT_WIDTH = 10;
    
    /** Default height */
    private static final int DEFAULT_HEIGHT = 10;
    
    /** Default velocity in x direction */
    private static final int DEFAULT_VELOCITY_X = 2;
    
    /** Default velocity in y direction */
    private static final int DEFAULT_VELOCITY_Y = 2;
    
    /**
     * Constructor for Ball class.
     * Initializes the ball with default values.
     */
    public Ball() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.velocityX = DEFAULT_VELOCITY_X;
        this.velocityY = DEFAULT_VELOCITY_Y;
    }
    
    /**
     * Moves the ball.
     * Updates the ball's position based on its velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Makes the ball bounce.
     * Reverses the y velocity to simulate a bounce.
     */
    public void bounce() {
        velocityY = -velocityY;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * @param other the object to check intersection with
     * @return true if the ball intersects with the other object, false otherwise
     */
    public boolean intersects(Brick other) {
        if (other == null || other.isDestroyed()) {
            return false;
        }
        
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
    
    /**
     * Gets the velocity in x direction.
     * @return the velocity in x direction
     */
    public int getVelocityX() {
        return velocityX;
    }
    
    /**
     * Gets the velocity in y direction.
     * @return the velocity in y direction
     */
    public int getVelocityY() {
        return velocityY;
    }
    
    /**
     * Sets the velocity in x direction.
     * @param velocityX the new velocity in x direction
     */
    public void setVelocityX(int velocityX) {
        this.velocityX = velocityX;
    }
    
    /**
     * Sets the velocity in y direction.
     * @param velocityY the new velocity in y direction
     */
    public void setVelocityY(int velocityY) {
        this.velocityY = velocityY;
    }
}