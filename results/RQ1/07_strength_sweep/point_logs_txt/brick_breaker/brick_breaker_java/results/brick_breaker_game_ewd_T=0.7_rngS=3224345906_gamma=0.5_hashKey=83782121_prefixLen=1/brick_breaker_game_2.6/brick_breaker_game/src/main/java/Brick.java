/**
 * Brick class represents a brick in the Brick Breaker game.
 * This class handles the state and destruction of individual bricks.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private int x;
    
    /** The y-coordinate of the brick's position. */
    private int y;
    
    /** The width of the brick. */
    private int width;
    
    /** The height of the brick. */
    private int height;
    
    /** Flag indicating whether the brick is active (not destroyed). */
    private boolean active;
    
    /** Default constructor for the Brick class. */
    public Brick() {
        this.x = 0;
        this.y = 0;
        this.width = 50;
        this.height = 20;
        this.active = true;
    }
    
    /**
     * Constructor for the Brick class with specified position.
     *
     * @param x the x-coordinate of the brick's position
     * @param y the y-coordinate of the brick's position
     */
    public Brick(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 50;
        this.height = 20;
        this.active = true;
    }
    
    /**
     * Destroys the brick by marking it as inactive.
     */
    public void destroy() {
        this.active = false;
    }
    
    /**
     * Gets the current x-coordinate of the brick.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the brick.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Checks if the brick is currently active (not destroyed).
     *
     * @return true if the brick is active, false otherwise
     */
    public boolean isActive() {
        return active;
    }
}