/**
 * Paddle class that represents the paddle controlled by the player.
 * This class handles the paddle's movement logic.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double x;
    
    /** The y-coordinate of the paddle's position. */
    private double y;
    
    /** The width of the paddle. */
    private static final double WIDTH = 100.0;
    
    /** The height of the paddle. */
    private static final double HEIGHT = 20.0;
    
    /** The speed at which the paddle moves. */
    private static final double SPEED = 5.0;
    
    /** Default constructor for Paddle class. */
    public Paddle() {
        // Initialize paddle at the bottom center of the screen
        this.x = 0.0;
        this.y = 0.0;
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x += SPEED;
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public double getWidth() {
        return this.WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public double getHeight() {
        return this.HEIGHT;
    }
}