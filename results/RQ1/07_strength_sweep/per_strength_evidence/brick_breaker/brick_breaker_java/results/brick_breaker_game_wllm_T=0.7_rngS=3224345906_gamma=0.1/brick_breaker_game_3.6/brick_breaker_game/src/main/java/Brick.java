/**
 * Brick class represents a brick that can be destroyed by the ball.
 * It handles the state of the brick and its destruction.
 */
public class Brick {
    /** X coordinate of the brick's position. */
    private double x;
    
    /** Y coordinate of the brick's position. */
    private double y;
    
    /** Width of the brick. */
    private static final int BRICK_WIDTH = 80;
    
    /** Height of the brick. */
    private static final int BRICK_HEIGHT = 30;
    
    /** Flag indicating whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Constructor for the Brick class.
     * Initializes the brick at the specified position.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Brick(double x, double y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }

    /**
     * Destroys the brick by marking it as destroyed.
     * This method can be extended to include visual effects or scoring.
     */
    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Checks if the brick has been destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.destroyed;
    }

    /**
     * Gets the X coordinate of the brick.
     *
     * @return the X coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the Y coordinate of the brick.
     *
     * @return the Y coordinate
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
        return BRICK_WIDTH;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public int getHeight() {
        return BRICK_HEIGHT;
    }
}