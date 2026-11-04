/**
 * Paddle class represents the paddle controlled by the player.
 * This class handles the movement of the paddle within the game boundaries.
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
    
    /** The minimum x-coordinate boundary for the paddle. */
    private static final double MIN_X = 0.0;
    
    /** The maximum x-coordinate boundary for the paddle. */
    private static final double MAX_X = 700.0; // Assuming game window width is 800
    
    /**
     * Default constructor initializes the paddle at the bottom center of the screen.
     */
    public Paddle() {
        this.x = (800.0 - WIDTH) / 2.0; // Centered horizontally
        this.y = 580.0; // Near the bottom of the screen
    }
    
    /**
     * Moves the paddle left or right based on the input direction.
     * The paddle is constrained within the game boundaries.
     *
     * @param direction -1 to move left, 1 to move right, 0 to stay still
     */
    public void move(int direction) {
        if (direction == -1) {
            // Move left
            this.x = Math.max(MIN_X, this.x - SPEED);
        } else if (direction == 1) {
            // Move right
            this.x = Math.min(MAX_X, this.x + SPEED);
        }
        // If direction is 0, do nothing
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.move(-1);
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.move(1);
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