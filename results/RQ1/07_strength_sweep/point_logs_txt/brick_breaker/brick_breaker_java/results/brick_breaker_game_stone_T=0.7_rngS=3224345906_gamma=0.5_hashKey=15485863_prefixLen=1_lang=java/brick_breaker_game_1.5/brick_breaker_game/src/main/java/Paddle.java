/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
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
        this.x = 0;
        this.y = 0;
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
     * Moves the paddle to the left.
     * Prevents the paddle from moving off the left edge of the screen.
     */
    public void moveLeft() {
        this.x = Math.max(0, this.x - SPEED);
    }

    /**
     * Moves the paddle to the right.
     * Prevents the paddle from moving off the right edge of the screen.
     */
    public void moveRight() {
        this.x = Math.min(800 - WIDTH, this.x + SPEED);
    }

    /**
     * Moves the paddle based on keyboard input.
     * This method can be called repeatedly to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this would respond to keyboard input
        // For now, we'll leave it empty as the movement is handled externally
    }
}