/**
 * Brick class represents a brick in the Brick Breaker game.
 * Bricks can be destroyed when hit by the ball.
 */
public class Brick {
    /** The x-coordinate of the brick's position. */
    private double xPosition;
    
    /** The y-coordinate of the brick's position. */
    private double yPosition;
    
    /** The width of the brick. */
    private double width;
    
    /** The height of the brick. */
    private double height;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;

    /**
     * Default constructor for the Brick class.
     * Initializes the brick with default values.
     */
    public Brick() {
        this.xPosition = 0.0;
        this.yPosition = 0.0;
        this.width = 75.0;
        this.height = 20.0;
        this.destroyed = false;
    }

    /**
     * Destroys the brick.
     * Marks the brick as destroyed so it can be removed from the game.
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
     * Gets the x-coordinate of the brick's position.
     *
     * @return the x-coordinate of the brick's position
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Sets the x-coordinate of the brick's position.
     *
     * @param xPosition the new x-coordinate of the brick's position
     */
    public void setXPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    /**
     * Gets the y-coordinate of the brick's position.
     *
     * @return the y-coordinate of the brick's position
     */
    public double getYPosition() {
        return yPosition;
    }

    /**
     * Sets the y-coordinate of the brick's position.
     *
     * @param yPosition the new y-coordinate of the brick's position
     */
    public void setYPosition(double yPosition) {
        this.yPosition = yPosition;
    }

    /**
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public double getWidth() {
        return width;
    }

    /**
     * Sets the width of the brick.
     *
     * @param width the new width of the brick
     */
    public void setWidth(double width) {
        this.width = width;
    }

    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public double getHeight() {
        return height;
    }

    /**
     * Sets the height of the brick.
     *
     * @param height the new height of the brick
     */
    public void setHeight(double height) {
        this.height = height;
    }
}