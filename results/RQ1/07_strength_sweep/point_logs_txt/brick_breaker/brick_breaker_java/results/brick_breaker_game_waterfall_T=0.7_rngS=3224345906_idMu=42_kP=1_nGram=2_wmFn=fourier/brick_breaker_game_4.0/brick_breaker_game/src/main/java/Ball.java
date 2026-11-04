/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private int x;
    
    /** Y coordinate of the ball's position. */
    private int y;
    
    /** X direction of the ball's movement (-1 for left, 1 for right). */
    private int directionX;
    
    /** Y direction of the ball's movement (-1 for up, 1 for down). */
    private int directionY;
    
    /** Size of the ball. */
    private static final int BALL_SIZE = 20;
    
    /** Speed of the ball movement. */
    private static final int BALL_SPEED = 5;
    
    /**
     * Constructs a new Ball at the specified position.
     *
     * @param x the x coordinate of the ball's position
     * @param y the y coordinate of the ball's position
     */
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        this.directionX = 1; // Start moving to the right
        this.directionY = -1; // Start moving up
    }
    
    /**
     * Moves the ball according to its current direction and speed.
     */
    public void move() {
        x += directionX * BALL_SPEED;
        y += directionY * BALL_SPEED;
    }
    
    /**
     * Changes the direction of the ball when it bounces.
     * @param newXDirection the new x direction (-1 or 1)
     * @param newYDirection the new y direction (-1 or 1)
     */
    public void bounce(int newXDirection, int newYDirection) {
        this.directionX = newXDirection;
        this.directionY = newYDirection;
    }
    
    /**
     * Sets the x direction of the ball.
     *
     * @param directionX the new x direction
     */
    public void setDirectionX(int directionX) {
        this.directionX = directionX;
    }
    
    /**
     * Sets the y direction of the ball.
     *
     * @param directionY the new y direction
     */
    public void setDirectionY(int directionY) {
        this.directionY = directionY;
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
        return BALL_SIZE;
    }
    
    /**
     * Gets the x direction of the ball.
     *
     * @return the x direction
     */
    public int getDirectionX() {
        return directionX;
    }
    
    /**
     * Gets the y direction of the ball.
     *
     * @return the y direction
     */
    public int getDirectionY() {
        return directionY;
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
        
        return (x < other.getX() + other.getWidth() &&
                x + BALL_SIZE > other.getX() &&
                y < other.getY() + other.getHeight() &&
                y + BALL_SIZE > other.getY());
    }
}