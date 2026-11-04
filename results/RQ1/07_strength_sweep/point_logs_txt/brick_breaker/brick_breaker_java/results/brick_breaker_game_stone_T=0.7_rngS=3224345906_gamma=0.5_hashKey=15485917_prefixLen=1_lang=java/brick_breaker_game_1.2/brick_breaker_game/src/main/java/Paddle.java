/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;
    
    /** Game area width. */
    private static final int GAME_WIDTH = 800;
    
    /** Game area height. */
    private static final int GAME_HEIGHT = 600;

    /**
     * Constructor for the Paddle class.
     *
     * @param x Initial x coordinate of the paddle
     * @param y Initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle horizontally.
     * This method updates the paddle's x position based on its current speed.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll keep it simple and just move it within bounds
        if (x < 0) {
            x = 0;
        } else if (x > GAME_WIDTH - WIDTH) {
            x = GAME_WIDTH - WIDTH;
        }
    }

    /**
     * Gets the current x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}