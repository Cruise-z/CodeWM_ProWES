/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    
    /** The x-coordinate of the paddle's position. */
    private double xPosition;
    
    /** The y-coordinate of the paddle's position. */
    private double yPosition;
    
    /** The width of the paddle. */
    private static final double WIDTH = 100.0;
    
    /** The height of the paddle. */
    private static final double HEIGHT = 20.0;
    
    /** The speed at which the paddle moves. */
    private static final double MOVE_SPEED = 5.0;
    
    /** Default constructor initializes the paddle at the bottom center of the screen. */
    public Paddle() {
        this.xPosition = 0.0;
        this.yPosition = 0.0;
    }
    
    /**
     * Moves the paddle left.
     */
    public void moveLeft() {
        this.xPosition -= MOVE_SPEED;
    }
    
    /**
     * Moves the paddle right.
     */
    public void moveRight() {
        this.xPosition += MOVE_SPEED;
    }
    
    /**
     * Gets the current x-position of the paddle.
     *
     * @return the x-position of the paddle
     */
    public double getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the current y-position of the paddle.
     *
     * @return the y-position of the paddle
     */
    public double getYPosition() {
        return this.yPosition;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public double getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public double getHeight() {
        return HEIGHT;
    }
}