/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position tracking.
 */
public class Paddle {
    /** The current x-coordinate of the paddle's left edge. */
    private double x;
    
    /** The current y-coordinate of the paddle's top edge. */
    private double y;
    
    /** The width of the paddle in pixels. */
    private final double width;
    
    /** The height of the paddle in pixels. */
    private final double height;
    
    /** The speed at which the paddle moves horizontally. */
    private final double speed;

    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle with default dimensions and position.
     */
    public Paddle() {
        this.width = 100.0;
        this.height = 20.0;
        this.speed = 5.0;
        this.x = 350.0; // Default x position (centered horizontally)
        this.y = 550.0; // Default y position (near bottom of screen)
    }

    /**
     * Moves the paddle horizontally based on its speed.
     * This method should be called each frame to update the paddle's position.
     */
    public void move() {
        // In a full implementation, this would handle input from the user
        // For now, we'll keep the paddle stationary
        // In a real game, this would be controlled by keyboard input
    }

    /**
     * Resets the paddle to its initial position.
     * This is typically called at the start of a new game or level.
     */
    public void resetPosition() {
        this.x = 350.0;
        this.y = 550.0;
    }

    /**
     * Gets the current x-coordinate of the paddle's left edge.
     *
     * @return the x-coordinate of the paddle's left edge
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the paddle's top edge.
     *
     * @return the y-coordinate of the paddle's top edge
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public double getWidth() {
        return width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public double getHeight() {
        return height;
    }

    /**
     * Gets the movement speed of the paddle.
     *
     * @return the speed of the paddle
     */
    public double getSpeed() {
        return speed;
    }
}