/**
 * Brick class represents a brick that can be destroyed by the ball.
 * It handles the state of the brick and its destruction.
 */
public class Brick {
    /** X coordinate of the brick's position. */
    private int x;
    
    /** Y coordinate of the brick's position. */
    private int y;
    
    /** Width of the brick. */
    private static final int BRICK_WIDTH = 100;
    
    /** Height of the brick. */
    private static final int BRICK_HEIGHT = 30;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Constructor to initialize the brick at a given position.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Brick(int x, int y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }

    /**
     * Destroys the brick.
     * Once destroyed, the brick cannot be destroyed again.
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
     * Gets the X coordinate of the brick.
     *
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the Y coordinate of the brick.
     *
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the width of the brick.
     *
     * @return brick width
     */
    public int getWidth() {
        return BRICK_WIDTH;
    }

    /**
     * Gets the height of the brick.
     *
     * @return brick height
     */
    public int getHeight() {
        return BRICK_HEIGHT;
    }
}