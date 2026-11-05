/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the state and destruction behavior of individual bricks.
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
     * Sets the destroyed flag to true, indicating the brick is no longer active.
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

    // Getters and setters for the brick properties
    public double getxPosition() {
        return xPosition;
    }

    public void setxPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    public double getyPosition() {
        return yPosition;
    }

    public void setyPosition(double yPosition) {
        this.yPosition = yPosition;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
}