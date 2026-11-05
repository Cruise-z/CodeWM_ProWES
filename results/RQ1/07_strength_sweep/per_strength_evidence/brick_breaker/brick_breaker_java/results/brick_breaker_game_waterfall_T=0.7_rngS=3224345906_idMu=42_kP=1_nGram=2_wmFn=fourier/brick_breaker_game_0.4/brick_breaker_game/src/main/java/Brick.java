/**
 * Brick class represents a brick that can be destroyed by the ball.
 * It handles the state of the brick and its destruction.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private int x;
    
    /** The y-coordinate of the brick's position. */
    private int y;
    
    /** The width of the brick. */
    private static final int WIDTH = 60;
    
    /** The height of the brick. */
    private static final int HEIGHT = 20;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Constructs a new Brick with the specified initial position.
     *
     * @param x the initial x-coordinate of the brick
     * @param y the initial y-coordinate of the brick
     */
    public Brick(int x, int y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }

    /**
     * Destroys the brick.
     * Marks the brick as destroyed so it won't be rendered or checked for collisions.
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
        return destroyed;
    }

    /**
     * Gets the x-coordinate of the brick.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the brick.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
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