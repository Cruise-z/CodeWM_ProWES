/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the brick's position and destruction state.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private double x;
    
    /** The y-coordinate of the brick's position. */
    private double y;
    
    /** The width of the brick. */
    private static final int WIDTH = 50;
    
    /** The height of the brick. */
    private static final int HEIGHT = 20;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Constructs a new Brick object with specified position.
     * 
     * @param x The x-coordinate of the brick's position
     * @param y The y-coordinate of the brick's position
     */
    public Brick(double x, double y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }

    /**
     * Destroys the brick by marking it as destroyed.
     * Once destroyed, the brick should not be rendered or collide with the ball.
     */
    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Checks if the brick is destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }

    /**
     * Gets the current x-coordinate of the brick.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the current y-coordinate of the brick.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}