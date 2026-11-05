/**
 * Paddle class that represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double x;
    
    /** The y-coordinate of the paddle's position. */
    private double y;
    
    /** The width of the paddle. */
    private static final int WIDTH = 100;
    
    /** The height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** The speed at which the paddle moves. */
    private static final int SPEED = 5;

    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle at the default position.
     */
    public Paddle() {
        this.x = 350.0; // Default x position
        this.y = 550.0; // Default y position
    }

    /**
     * Sets the position of the paddle.
     *
     * @param x the x-coordinate of the paddle's position
     * @param y the y-coordinate of the paddle's position
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the x-coordinate of the paddle's position.
     *
     * @return the x-coordinate of the paddle's position
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the paddle's position.
     *
     * @return the y-coordinate of the paddle's position
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Moves the paddle left by the speed amount.
     * Ensures the paddle doesn't move outside the left boundary of the screen.
     */
    public void moveLeft() {
        if (x > 0) {
            x -= SPEED;
        }
    }

    /**
     * Moves the paddle right by the speed amount.
     * Ensures the paddle doesn't move outside the right boundary of the screen.
     */
    public void moveRight() {
        if (x < 800 - WIDTH) {
            x += SPEED;
        }
    }

    /**
     * Moves the paddle based on its current state.
     * This method is called every frame to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this would handle input events
        // For now, we'll leave it empty as the movement is handled elsewhere
    }
}