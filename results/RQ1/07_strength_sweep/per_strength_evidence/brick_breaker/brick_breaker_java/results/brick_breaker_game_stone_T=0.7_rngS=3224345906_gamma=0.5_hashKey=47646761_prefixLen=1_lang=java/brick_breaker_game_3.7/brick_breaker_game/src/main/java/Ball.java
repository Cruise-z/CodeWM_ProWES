/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the ball's movement, position, and bouncing behavior.
 */
public class Ball {
    /** X coordinate of the ball */
    private int x;
    
    /** Y coordinate of the ball */
    private int y;
    
    /** Size of the ball (diameter) */
    private static final int SIZE = 10;
    
    /** Horizontal velocity of the ball */
    private int velocityX;
    
    /** Vertical velocity of the ball */
    private int velocityY;
    
    /** Speed of the ball movement */
    private static final int SPEED = 3;
    
    /**
     * Constructor for the Ball class.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityX = SPEED;
        this.velocityY = SPEED;
    }
    
    /**
     * Moves the ball according to its velocity.
     * Updates the ball's position based on its current velocities.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * 
     * @param horizontal true if bouncing off a horizontal surface (wall or paddle), 
     *                   false if bouncing off a vertical surface (ceiling or floor)
     */
    public void bounce(boolean horizontal) {
        if (horizontal) {
            this.velocityX = -this.velocityX;
        } else {
            this.velocityY = -this.velocityY;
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
        
        // Simple rectangle intersection check
        return this.x < otherX + otherWidth &&
               this.x + SIZE > otherX &&
               this.y < otherY + otherHeight &&
               this.y + SIZE > otherY;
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
     * Gets the size of the ball.
     * 
     * @return size
     */
    public int getSize() {
        return this.SIZE;
    }
}