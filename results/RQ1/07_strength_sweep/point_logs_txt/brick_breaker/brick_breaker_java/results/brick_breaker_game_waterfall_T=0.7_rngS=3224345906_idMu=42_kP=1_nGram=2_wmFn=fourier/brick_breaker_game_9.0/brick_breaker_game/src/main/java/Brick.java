/**
 * Brick class represents a brick that can be destroyed by the ball.
 * It handles the state and destruction logic of individual bricks.
 */
public class Brick {
    
    /** The x-coordinate of the brick's position. */
    private double xPosition;
    
    /** The y-coordinate of the brick's position. */
    private double yPosition;
    
    /** The width of the brick. */
    private static final double WIDTH = 80.0;
    
    /** The height of the brick. */
    private static final double HEIGHT = 30.0;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /** Default constructor initializes the brick at a specific position. */
    public Brick() {
        this.xPosition = 0.0;
        this.yPosition = 0.0;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick by setting its destroyed flag to true.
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
     * Gets the current x-position of the brick.
     *
     * @return the x-position of the brick
     */
    public double getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the current y-position of the brick.
     *
     * @return the y-position of the brick
     */
    public double getYPosition() {
        return this.yPosition;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return the width of the brick
     */
    public double getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height of the brick
     */
    public double getHeight() {
        return HEIGHT;
    }
}